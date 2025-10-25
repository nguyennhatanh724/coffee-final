package com.coffee.service;

import com.coffee.entity.Product;
import com.coffee.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAllProducts() {

        return productRepo.findAll();
    }

    public void saveProduct(Product o) {

        productRepo.save(o);
    }

    public Product getProductById(String id) {
        return productRepo.findById(id).get();
    }

    public void deleteProduct(Product o) {
        productRepo.delete(o);
    }

    public void deleteProduct(String id) {
        productRepo.deleteById(id);
    }

}
