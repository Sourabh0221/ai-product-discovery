package com.ai_product_discovery.ai_product_discovery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreationRequest {

    private String name;
    private String brand;
    private String category;
    private String description;
    private BigDecimal price;
    private String warranty;
    private Processor processor;
    private Storage storage;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Processor {
        private String brand;
        private String model;
        private Integer cores;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Storage {
        private String type;
        private Integer capacityGb;
    }
}
