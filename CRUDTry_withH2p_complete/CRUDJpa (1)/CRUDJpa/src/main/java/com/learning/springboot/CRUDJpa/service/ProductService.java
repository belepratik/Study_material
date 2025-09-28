package com.learning.springboot.CRUDJpa.service;

import com.learning.springboot.CRUDJpa.entity.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(Product product);

    Product updateProduct(Product product) throws Exception;

    List< Product > getAllProduct();

    Product getProductById(long productId) throws Exception;

    void deleteProduct(long id) throws Exception;

}
