package com.ai_product_discovery.ai_product_discovery.controllers;

import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationRequest;
import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationResponse;
import com.ai_product_discovery.ai_product_discovery.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/product")
public class discoveryController {

    public final ProductService productService;


    @PostMapping
    public ResponseEntity<ProductCreationResponse> productCreation(@RequestBody ProductCreationRequest productCreationRequest)
    {
        return ResponseEntity.ok(productService.createProduct(productCreationRequest));
    }

    @GetMapping
    public ResponseEntity<List<ProductCreationResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductCreationResponse> getProductById(@PathVariable long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductCreationResponse> updateProduct(@PathVariable long id,
                                                                  @RequestBody ProductCreationRequest productCreationRequest) {
        return ResponseEntity.ok(productService.updateProduct(productCreationRequest, id));
    }


    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable long productId)
    {
        productService.deleteProductById(productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/createMany")
    public ResponseEntity<List<ProductCreationResponse>> createListOfProducts(@RequestBody List<ProductCreationRequest> productCreationRequests)
    {
        return ResponseEntity.ok(productService.createProducts(productCreationRequests));
    }

}
