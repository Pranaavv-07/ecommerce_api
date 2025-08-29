package com.pranaavv.ecommerce_api.Repositories;

import com.pranaavv.ecommerce_api.Entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<CartItem,Long>{}

