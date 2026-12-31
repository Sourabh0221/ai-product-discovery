package com.ai_product_discovery.ai_product_discovery.service;

import com.ai_product_discovery.ai_product_discovery.dto.ReindexResponse;
import com.ai_product_discovery.ai_product_discovery.entity.Product;

public interface ProductIndexService {

    void indexProduct(Product product);

    void reindexProduct(Product product);

    void removeProduct(long productId);

    ReindexResponse reindexAllProduct();

}
