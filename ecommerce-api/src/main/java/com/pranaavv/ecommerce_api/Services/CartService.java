package com.pranaavv.ecommerce_api.Services;

import com.pranaavv.ecommerce_api.Entities.CartItem;
import com.pranaavv.ecommerce_api.Repositories.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartRepository repo;

    public CartService(CartRepository repo){
        this.repo=repo;
    }

    public CartItem addToCart(CartItem item){
        return repo.save(item);
    }
    public List<CartItem> viewCart(){
        return repo.findAll();
    }
    public void deleteItem(Long id){
        repo.deleteById(id);
    }
}
