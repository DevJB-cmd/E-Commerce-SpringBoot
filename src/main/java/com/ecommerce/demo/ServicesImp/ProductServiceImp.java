package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.ProductService;
import com.ecommerce.demo.entity.Provider;
import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.entity.SubCategory;
import com.ecommerce.demo.repository.ProductRepository;
import com.ecommerce.demo.repository.ProviderRepository;
import com.ecommerce.demo.repository.SubCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;
    private final ProviderRepository providerRepository;
    private final SubCategoryRepository subCategoryRepository;

    public ProductServiceImp(
            ProductRepository productRepository,
            ProviderRepository providerRepository,
            SubCategoryRepository subCategoryRepository
    ) {
        this.productRepository = productRepository;
        this.providerRepository = providerRepository;
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public Product save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Produit invalide.");
        }
        product.setId(null);
        if (product.getProvider() == null || product.getProvider().getId() == null) {
            throw new IllegalArgumentException("Le fournisseur est obligatoire.");
        }
        if (product.getSubCategory() == null || product.getSubCategory().getId() == null) {
            throw new IllegalArgumentException("La sous-categorie est obligatoire.");
        }
        Provider provider = providerRepository.findById(product.getProvider().getId())
                .orElseThrow(() -> new IllegalArgumentException("Fournisseur introuvable."));
        SubCategory subCategory = subCategoryRepository.findById(product.getSubCategory().getId())
                .orElseThrow(() -> new IllegalArgumentException("Sous-categorie introuvable."));
        product.setProvider(provider);
        product.setSubCategory(subCategory);
        Product saved = productRepository.save(product);
        return saved;
    }

    @Override
    public Product update(Product product, long id) {
        Product productFind = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable."));
        productFind.setName(product.getName());
        productFind.setPrice(product.getPrice());
        productFind.setQuantity(product.getQuantity());
        if (product.getProvider() == null || product.getProvider().getId() == null) {
            throw new IllegalArgumentException("Le fournisseur est obligatoire.");
        }
        if (product.getSubCategory() == null || product.getSubCategory().getId() == null) {
            throw new IllegalArgumentException("La sous-categorie est obligatoire.");
        }
        Provider provider = providerRepository.findById(product.getProvider().getId())
                .orElseThrow(() -> new IllegalArgumentException("Fournisseur introuvable."));
        SubCategory subCategory = subCategoryRepository.findById(product.getSubCategory().getId())
                .orElseThrow(() -> new IllegalArgumentException("Sous-categorie introuvable."));
        productFind.setProvider(provider);
        productFind.setSubCategory(subCategory);

        Product update = productRepository.save(productFind);
        return update;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Product productFind = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable."));
        productRepository.deleteById(productFind.getId());
    }

    @Override
    public Product findById(long id) {
        Product productFind = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable."));
        return productFind;
    }
}
