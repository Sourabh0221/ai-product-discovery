package com.ai_product_discovery.ai_product_discovery.controllers;

import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchResponse;
import com.ai_product_discovery.ai_product_discovery.service.ProductSemanticSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class semanticSearchController {

    private final ProductSemanticSearchService productSemanticSearchService;

    @PostMapping
    public ResponseEntity<ProductSearchResponse> productSearch(@RequestBody ProductSearchRequest productSearchRequest)
    {
        return ResponseEntity.ok(productSemanticSearchService.semanticSearch(productSearchRequest));
    }

}
