package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.SubCategoryService;
import com.ecommerce.demo.entity.Category;
import com.ecommerce.demo.entity.SubCategory;
import com.ecommerce.demo.repository.CategoryRepository;
import com.ecommerce.demo.repository.SubCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubCategoryServiceImp implements SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;

    public SubCategoryServiceImp(SubCategoryRepository subCategoryRepository, CategoryRepository categoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public SubCategory save(SubCategory subCategory) {
        if (subCategory == null || subCategory.getCategory() == null || subCategory.getCategory().getId() == null) {
            throw new IllegalArgumentException("La categorie est obligatoire.");
        }
        Category category = categoryRepository.findById(subCategory.getCategory().getId())
                .orElseThrow(() -> new IllegalArgumentException("Categorie introuvable."));
        subCategory.setCategory(category);
        SubCategory saved = subCategoryRepository.save(subCategory);
        return saved;
    }

    @Override
    public SubCategory update(SubCategory subCategory, long id) {
        SubCategory subCategoryFind = subCategoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sous-categorie introuvable."));
        if (subCategory == null || subCategory.getCategory() == null || subCategory.getCategory().getId() == null) {
            throw new IllegalArgumentException("La categorie est obligatoire.");
        }
        Category category = categoryRepository.findById(subCategory.getCategory().getId())
                .orElseThrow(() -> new IllegalArgumentException("Categorie introuvable."));
        subCategoryFind.setName(subCategory.getName());
        subCategoryFind.setCategory(category);

        SubCategory update = subCategoryRepository.save(subCategoryFind);
        return update;
    }

    @Override
    public List<SubCategory> findAll() {
        return subCategoryRepository.findAll();
    }

    @Override
    public void delete(long id) {
        SubCategory subCategoryFind = subCategoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sous-categorie introuvable."));
        subCategoryRepository.deleteById(subCategoryFind.getId());
    }

    @Override
    public SubCategory findById(long id) {
        SubCategory subCategoryFind = subCategoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Sous-categorie introuvable."));
        return subCategoryFind;
    }
}
