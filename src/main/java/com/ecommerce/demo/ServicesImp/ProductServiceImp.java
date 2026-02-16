package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.ProductService;
import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImp(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product save(Product product) {
        Product saved = productRepository.save(product);
        return saved;
    }

    @Override
    public Product update(Product product, long id) {
        Product productFind = productRepository.findById(id).orElse(null);
        productFind.setName(product.getName());
        productFind.setPrice(product.getPrice());
        productFind.setQuantity(product.getQuantity());
        productFind.setProvider(product.getProvider());
        productFind.setSubCategory(product.getSubCategory());

        Product update = productRepository.save(productFind);
        return update;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Product productFind = productRepository.findById(id).orElse(null);
        productRepository.deleteById(productFind.getId());
    }

    @Override
    public Product findById(long id) {
        Product productFind = productRepository.findById(id).orElse(null);
        return productFind;
    }
}
