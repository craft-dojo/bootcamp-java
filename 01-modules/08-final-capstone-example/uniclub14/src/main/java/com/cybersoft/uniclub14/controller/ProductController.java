package com.cybersoft.uniclub14.controller;

import com.cybersoft.uniclub14.request.InsertProductRequest;
import com.cybersoft.uniclub14.response.BaseResponse;
import com.cybersoft.uniclub14.services.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired private ProductService productService;

    @PostMapping
    public ResponseEntity<?> insertProduct(InsertProductRequest request) {
        BaseResponse response = BaseResponse.success(null);

        productService.insertProduct(request);

        return ResponseEntity.ok(response);
    }
}
