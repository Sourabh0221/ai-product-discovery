package com.ai_product_discovery.ai_product_discovery.repository;

import com.ai_product_discovery.ai_product_discovery.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long>{}
