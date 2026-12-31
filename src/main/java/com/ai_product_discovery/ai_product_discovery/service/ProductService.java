package com.ai_product_discovery.ai_product_discovery.service;

import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationRequest;
import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationResponse;

import java.util.List;

public interface ProductService {


    ProductCreationResponse createProduct(ProductCreationRequest productCreationRequest);

    ProductCreationResponse updateProduct(ProductCreationRequest productCreationRequest, long productId);

    List<ProductCreationResponse> findAll();

    ProductCreationResponse getProductById(long productId);

    void deleteProductById(long productId);

    List<ProductCreationResponse> createProducts(List<ProductCreationRequest> productCreationRequests);
}
