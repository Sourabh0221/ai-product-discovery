package com.ai_product_discovery.ai_product_discovery.service.Impl;

import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationRequest;
import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationResponse;
import com.ai_product_discovery.ai_product_discovery.entity.Product;
import com.ai_product_discovery.ai_product_discovery.repository.ProductRepo;
import com.ai_product_discovery.ai_product_discovery.service.ProductDocumentService;
import com.ai_product_discovery.ai_product_discovery.service.ProductIndexService;
import com.ai_product_discovery.ai_product_discovery.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springdoc.webmvc.ui.SwaggerIndexTransformer;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class productServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final ModelMapper modelMapper;
    private final ProductIndexService productIndexService;
    private final PgVectorStore vectorStore;
    private final SwaggerIndexTransformer indexPageTransformer;

    @Override
    @Transactional
    public ProductCreationResponse createProduct(ProductCreationRequest productCreationRequest) {
        Product product = modelMapper.map(productCreationRequest, Product.class);
        product.setStatus("ACTIVE");

        Product saved = productRepo.save(product);
        productIndexService.indexProduct(saved);

        return toResponse(saved);
    }

    @Override
    @Transactional
    public ProductCreationResponse updateProduct(ProductCreationRequest productCreationRequest, long productId) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

        modelMapper.map(productCreationRequest, product);
        Product saved = productRepo.save(product);
        productIndexService.reindexProduct(saved);

        return toResponse(saved);
    }

    @Override
    public List<ProductCreationResponse> findAll() {
        return productRepo.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ProductCreationResponse getProductById(long productId) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found: " + productId));
        return toResponse(product);
    }

    @Override
    @Transactional
    public void deleteProductById(long productId) {
        try {
            productRepo.deleteById(productId);
            productIndexService.removeProduct(productId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Transactional
    public List<ProductCreationResponse> createProducts(List<ProductCreationRequest> productCreationRequests) {
        return productCreationRequests.stream()
                .map(this::createProduct)
                .toList();
    }


    private ProductCreationResponse toResponse(Product product) {
        ProductCreationResponse response = modelMapper.map(product, ProductCreationResponse.class);

        if (product.getProcessor() != null) {
            response.setProcessor(product.getProcessor().getBrand() + " "
                    + product.getProcessor().getModel() + " ("
                    + product.getProcessor().getCores() + " cores)");
        }
        if (product.getStorage() != null) {
            response.setStorage(product.getStorage().getCapacityGb() + "GB "
                    + product.getStorage().getType());
        }
        return response;
    }
}
