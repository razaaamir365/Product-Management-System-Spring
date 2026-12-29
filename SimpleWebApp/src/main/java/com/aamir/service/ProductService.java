package com.aamir.service;

import com.aamir.model.Product;
import com.aamir.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository repository;

    ProductService(ProductRepository repository){
        this.repository = repository;
    }

//    List<Product> product = new ArrayList<>(Arrays.asList(
//            new Product(101, "Iphone", 50000),
//            new Product(102, "Canon Camera", 70000),
//            new Product(103, "Laptop", 90000)));

    public List<Product> getProducts(){
        return repository.findAll();
    }

    public Product getProductById(int prodId){
        return repository.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod){
        repository.save(prod);
    }


    public void updateProduct(Product prod) {
        repository.save(prod);
    }

    public void deleteProduct(int prodId) {
        repository.deleteById(prodId);
    }
}
