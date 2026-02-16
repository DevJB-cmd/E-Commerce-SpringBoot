package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.Product;

import java.util.List;

public interface ProductService {

    Product save(Product product);

    Product update(Product product, long id);

    List<Product> findAll();

    void delete(long id);

    Product findById(long id);
}
