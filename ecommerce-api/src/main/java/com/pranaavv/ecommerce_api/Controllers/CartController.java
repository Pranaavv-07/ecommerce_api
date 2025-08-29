package com.pranaavv.ecommerce_api.Controllers;

import com.pranaavv.ecommerce_api.Entities.CartItem;
import com.pranaavv.ecommerce_api.Services.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService service;

    public CartController(CartService service){
        this.service=service;
    }
    @PostMapping("/add")
    public CartItem addToCart(@RequestBody CartItem c){
        return service.addToCart(c);
    }

    @GetMapping("/view")
    public List<CartItem> viewCart(){
        return service.viewCart();
    }

    @DeleteMapping("/remove/{id}")
    public void deleteItem(@PathVariable long id){
        service.deleteItem(id);
    }

}
