package com.pranaavv.ecommerce_api.Services;

import com.pranaavv.ecommerce_api.Entities.Product;
import com.pranaavv.ecommerce_api.Repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo=repo;
    }

    public Product addProduct(Product p){
        return repo.save(p);
    }
    public List<Product> getAllProduct(){
        return repo.findAll();
    }
    public Product updateProduct(Long id,Product p){
        p.setId(id);
        return repo.save(p);
    }
    public void deleteProduct(long id){
        repo.deleteById(id);
    }
}
