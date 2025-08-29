package com.pranaavv.ecommerce_api.Services;

import com.pranaavv.ecommerce_api.Entities.CartItem;
import com.pranaavv.ecommerce_api.Entities.Order;
import com.pranaavv.ecommerce_api.Entities.Product;
import com.pranaavv.ecommerce_api.Repositories.CartRepository;
import com.pranaavv.ecommerce_api.Repositories.OrderRepository;
import com.pranaavv.ecommerce_api.Repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;


    public OrderService(OrderRepository orderRepo, CartRepository cartRepo, ProductRepository productRepo){
        this.orderRepo=orderRepo;
        this.cartRepo=cartRepo;
        this.productRepo=productRepo;
    }

    public Order placeOrder(){
        List<CartItem> cartItems=cartRepo.findAll();
        double total=0;

        for(CartItem item:cartItems){
            Product p =productRepo.getReferenceById(item.getProductId());
            if(p.getStock()<item.getQuantity()){
                throw new RuntimeException("Not enough stock for"+p.getName());
            }
            p.setStock(p.getStock()- item.getQuantity());
            productRepo.save(p);
            total+=p.getPrice()* item.getQuantity();
        }
        Order order=new Order();
        order.setCartItems(cartItems);
        order.setTotalPrice(total);
        orderRepo.save(order);

        cartRepo.deleteAll();
        return order;
    }
    public List<Order> getAllOrder(){
        return orderRepo.findAll();
    }

}
