package com.ai_product_discovery.ai_product_discovery.service;


import com.ai_product_discovery.ai_product_discovery.entity.Product;
import org.springframework.ai.document.Document;

import java.util.List;
import java.util.Map;

public interface ProductDocumentService {

    List<Document> toDocuments(Product product);

    Document toDocument(Product product);

    Map<String, Object> toMetadata(Product product);

    public String documentIdFor(Long id);
}
