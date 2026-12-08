package com.cybersoft.uniclub14.services.imp;

import com.cybersoft.uniclub14.dto.ProductDTO;
import com.cybersoft.uniclub14.entity.*;
import com.cybersoft.uniclub14.exception.SaveDatabaseException;
import com.cybersoft.uniclub14.repository.ProductRepository;
import com.cybersoft.uniclub14.repository.VariantRepository;
import com.cybersoft.uniclub14.request.InsertProductRequest;
import com.cybersoft.uniclub14.services.FileServices;
import com.cybersoft.uniclub14.services.ProductService;
import com.cybersoft.uniclub14.utils.CheckSumUtils;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class ProductServiceImp implements ProductService {
    private static final String PRODUCT_CACHE_KEY = "product";

    @Autowired private StringRedisTemplate stringRedisTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired private FileServices fileServices;

    @Autowired private ProductRepository productRepository;

    @Autowired private VariantRepository variantRepository;

    @Transactional // mặc định rollback sẽ là runtime exception
    @Override
    public void insertProduct(InsertProductRequest request) {

        String checkSum = CheckSumUtils.calculateSHA256(request.file());

        if (checkSum.equals(request.checkSum())) {
            fileServices.saveFile(request.file());

            BrandEntity brandEntity = BrandEntity.builder().id(request.idBranch()).build();

            ProductEntity newProduct =
                    ProductEntity.builder()
                            .name(request.productName())
                            .description(request.description())
                            .price(request.price())
                            .brand(brandEntity)
                            .build();

            productRepository.save(newProduct);

            SizeEntity size = SizeEntity.builder().id(request.idSize()).build();
            ColorEntity color = ColorEntity.builder().id(request.idColor()).build();
            VariantEntity newVariant =
                    VariantEntity.builder()
                            .images(request.file().getOriginalFilename())
                            .quantity(request.quantity())
                            .price(request.price())
                            .product(newProduct)
                            .color(color)
                            .size(size)
                            .build();

            try {
                variantRepository.save(newVariant);
            } catch (Exception e) {
                throw new SaveDatabaseException(e.getMessage());
            }
        }
    }

    @Override
    public List<ProductDTO> getProducts() {
        try {
            String cachedData = stringRedisTemplate.opsForValue().get(PRODUCT_CACHE_KEY);

            if (cachedData != null) {
                return objectMapper.readValue(cachedData, new TypeReference<List<ProductDTO>>() {});
            }

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        List<ProductDTO> products =
                productRepository.findAll().stream().map(ProductDTO::mapToDTO).toList();

        // 3. Lưu dữ liệu vào Redis
        try {
            String json = objectMapper.writeValueAsString(products);

            stringRedisTemplate.opsForValue().set(PRODUCT_CACHE_KEY, json);

        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
        return products;
    }
}
