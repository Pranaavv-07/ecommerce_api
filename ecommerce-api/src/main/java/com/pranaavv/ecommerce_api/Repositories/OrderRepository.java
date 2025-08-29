package com.pranaavv.ecommerce_api.Repositories;

import com.pranaavv.ecommerce_api.Entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{}