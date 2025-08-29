package com.pranaavv.ecommerce_api.Controllers;

import com.pranaavv.ecommerce_api.Entities.Order;
import com.pranaavv.ecommerce_api.Services.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service){
        this.service=service;
    }
    @PostMapping("/placeorder")
    public Order placeOrder(){
        return service.placeOrder();
    }
    @GetMapping
    public List<Order> getOrder(){
        return service.getAllOrder();
    }
}
