package com.ai_product_discovery.ai_product_discovery.service;

import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchResponse;

public interface ProductSemanticSearchService {
    ProductSearchResponse semanticSearch(ProductSearchRequest productSearchRequest);

}
