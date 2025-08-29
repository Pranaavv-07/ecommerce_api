package com.pranaavv.ecommerce_api.Repositories;

import com.pranaavv.ecommerce_api.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{}
