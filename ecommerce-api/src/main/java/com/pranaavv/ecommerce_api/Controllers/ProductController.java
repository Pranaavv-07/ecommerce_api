package com.pranaavv.ecommerce_api.Controllers;

import com.pranaavv.ecommerce_api.Entities.Product;
import com.pranaavv.ecommerce_api.Services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service){
        this.service=service;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product p){
        return service.addProduct(p);
    }

    @GetMapping
    public List<Product> getAll(){
        return service.getAllProduct();
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable long id,@RequestBody Product p){
        return service.updateProduct(id,p);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable long id){
        service.deleteProduct(id);
    }
}
