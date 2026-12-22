package com.Engine.dynamicPricing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Engine.dynamicPricing.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
