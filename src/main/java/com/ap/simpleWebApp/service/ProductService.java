package com.ap.simpleWebApp.service;

import com.ap.simpleWebApp.model.Product;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
@Service

public class ProductService {
    List<Product> products = Arrays.asList(
            new Product(101,"Iphone",500000),
            new Product(102,"Cannon camra", 709900),
            new Product(103 , "Shrue mic",1000000 ));
    public List<Product> getProducts(){
        return products;
    }



}
