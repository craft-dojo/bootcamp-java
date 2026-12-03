package com.cybersoft.uniclub14.services;

import com.cybersoft.uniclub14.dto.ProductDTO;
import com.cybersoft.uniclub14.request.InsertProductRequest;

import java.util.List;

public interface ProductService {
    void insertProduct(InsertProductRequest request);

    List<ProductDTO> getProducts();
}
