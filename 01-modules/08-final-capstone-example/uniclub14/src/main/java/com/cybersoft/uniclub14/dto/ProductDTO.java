package com.cybersoft.uniclub14.dto;

import com.cybersoft.uniclub14.entity.ProductEntity;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private int id;
    private String name;
    private String images;
    private BigDecimal price;

    public static ProductDTO mapToDTO(ProductEntity entity) {
        String image =
                entity.getVariants().isEmpty() ? "" : entity.getVariants().getFirst().getImages();

        return ProductDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .images(image)
                .price(entity.getPrice())
                .build();
    }
}
