package com.ai_product_discovery.ai_product_discovery.service.Impl;

import com.ai_product_discovery.ai_product_discovery.entity.Product;
import com.ai_product_discovery.ai_product_discovery.service.ProductDocumentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductDocumentServiceImpl implements ProductDocumentService {

    @Override
    public Document toDocument(Product product) {
        return Document.builder()
                .id(documentIdFor(product.getId()))
                .text(toText(product))
                .metadata(toMetadata(product))
                .build();
    }

    @Override
    public Map<String, Object> toMetadata(Product product) {
        Map<String, Object> metadata = new HashMap<>();

        put(metadata, "id", product.getId());
        put(metadata, "name", product.getName());
        put(metadata, "brand", product.getBrand());
        put(metadata, "category", product.getCategory());
        put(metadata, "description", product.getDescription());
        put(metadata, "price", product.getPrice());
        put(metadata, "warranty", product.getWarranty());
        put(metadata, "status", product.getStatus());

        if (product.getProcessor() != null) {
            put(metadata, "processorBrand", product.getProcessor().getBrand());
            put(metadata, "processorModel", product.getProcessor().getModel());
            put(metadata, "processorCores", product.getProcessor().getCores());
        }
        if (product.getStorage() != null) {
            put(metadata, "storageType", product.getStorage().getType());
            put(metadata, "storageCapacityGb", product.getStorage().getCapacityGb());
        }

        return metadata;
    }

    @Override
    public List<Document> toDocuments(Product product) {
        return List.of(toDocument(product));
    }

    private String toText(Product product) {
        StringBuilder sb = new StringBuilder();
        sb.append("Product: ").append(product.getName()).append("\n");
        sb.append("Brand: ").append(product.getBrand()).append("\n");
        sb.append("Category: ").append(product.getCategory()).append("\n");
        sb.append("Description: ").append(product.getDescription()).append("\n");
        sb.append("Price: ").append(product.getPrice()).append("\n");

        if (product.getProcessor() != null) {
            sb.append("Processor: ").append(product.getProcessor().getBrand()).append(" ")
                    .append(product.getProcessor().getModel()).append(" (")
                    .append(product.getProcessor().getCores()).append(" cores)\n");
        }
        if (product.getStorage() != null) {
            sb.append("Storage: ").append(product.getStorage().getCapacityGb())
                    .append("GB ").append(product.getStorage().getType()).append("\n");
        }
        return sb.toString();
    }

    public String documentIdFor(Long id) {
        return UUID.nameUUIDFromBytes(("product-id" + id).getBytes(StandardCharsets.UTF_8)).toString();
    }

    private void put(Map<String, Object> metadata, String key, Object value) {
        if (value != null) {
            metadata.put(key, String.valueOf(value));
        }
    }
}
