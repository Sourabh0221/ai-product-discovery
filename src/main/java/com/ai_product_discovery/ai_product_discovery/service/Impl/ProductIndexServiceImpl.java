package com.ai_product_discovery.ai_product_discovery.service.Impl;

import com.ai_product_discovery.ai_product_discovery.dto.ReindexResponse;
import com.ai_product_discovery.ai_product_discovery.entity.Product;
import com.ai_product_discovery.ai_product_discovery.repository.ProductRepo;
import com.ai_product_discovery.ai_product_discovery.service.ProductDocumentService;
import com.ai_product_discovery.ai_product_discovery.service.ProductIndexService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductIndexServiceImpl implements ProductIndexService {

    private final VectorStore vectorStore;
    private final ProductDocumentService productDocumentService;
    private final ProductRepo productRepo;

    @Override
    public void indexProduct(Product product) {

        List<Document> documentList = productDocumentService.toDocuments(product);
        vectorStore.add(documentList);
    }

    @Override
    @Transactional
    public void reindexProduct(Product product) {
        String productIndexId = productDocumentService.documentIdFor(product.getId());
        vectorStore.delete(List.of(productIndexId));
        vectorStore.add(productDocumentService.toDocuments(product));
    }

    @Override
    public void removeProduct(long productId) {
        String productIndexId = productDocumentService.documentIdFor(productId);
        vectorStore.delete(List.of(productIndexId));
    }

    @Override
    @Transactional
    public ReindexResponse reindexAllProduct() {
        List<Product> allProducts = productRepo.findAll();
        int success =0;
        int failure = 0;
        for (Product product : allProducts)
        {

            try {
                String productIndexId = productDocumentService.documentIdFor(product.getId());
                vectorStore.delete(List.of(productIndexId));
                vectorStore.add(productDocumentService.toDocuments(product));
                success++;
            } catch (Exception e) {
                failure++;
                log.error("Error while reIndexing the product {} , Error reason {}",product,e.getMessage());
            }

        }
        return ReindexResponse.builder().totalProducts(allProducts.size())
                .indexedProducts(success)
                .failedProducts(failure)
                .build();
    }
}
