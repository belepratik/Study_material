package com.learning.springboot.CRUDJpa.service;


import com.learning.springboot.CRUDJpa.entity.Product;
import com.learning.springboot.CRUDJpa.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceIMPL implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Product product) throws Exception {
        Optional < Product > productDb = this.productRepository.findById(product.getId());

        if (productDb.isPresent()) {
            Product productUpdate = productDb.get();
            productUpdate.setId(product.getId());
            productUpdate.setName(product.getName());
            productUpdate.setDescription(product.getDescription());
            productRepository.save(productUpdate);
            return productUpdate;
        } else {
            throw new Exception("Record not Found");
        }
    }

    @Override
    public List<Product> getAllProduct() {
        return this.productRepository.findAll();
    }

    @Override
    public Product getProductById(long productId) throws Exception {
        Optional < Product > productDb = this.productRepository.findById(productId);

        if (productDb.isPresent()) {
            return productDb.get();
        } else {
            throw new Exception("Not Found");
        }
    }

    @Override
    public void deleteProduct(long id) throws Exception {
        Optional < Product > productDb = this.productRepository.findById(id);

        if (productDb.isPresent()) {
            this.productRepository.delete(productDb.get());
        } else {
            throw new Exception("Record not found");
        }
    }
    
}
