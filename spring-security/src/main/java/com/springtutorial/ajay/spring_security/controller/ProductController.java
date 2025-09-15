package com.springtutorial.ajay.spring_security.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("")
public class ProductController {
    public record Product(String id,String name, String price){};

    List<Product> productList = new ArrayList<>(List.of(
            new Product("1","iPhone", "100.0"),
            new Product("2","Mac book", "500.0"),
            new Product("3","iPad", "150.0")
    ));


    @GetMapping("product")
    public List<Product> getProductList() {
        return productList;
    }

    @PostMapping("product")
    public Product addProduct(@RequestBody Product product){
        productList.add(product);
        return product;
    }
}
