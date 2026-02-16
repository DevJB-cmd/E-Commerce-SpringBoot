package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.CategoryService;
import com.ecommerce.demo.entity.Category;
import com.ecommerce.demo.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImp(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category save(Category category) {
        Category saved = categoryRepository.save(category);
        return saved;
    }

    @Override
    public Category update(Category category, long id) {
        Category categoryFind = categoryRepository.findById(id).orElse(null);
        categoryFind.setName(category.getName());

        Category update = categoryRepository.save(categoryFind);
        return update;
    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Category categoryFind = categoryRepository.findById(id).orElse(null);
        categoryRepository.deleteById(categoryFind.getId());
    }

    @Override
    public Category findById(long id) {
        Category categoryFind = categoryRepository.findById(id).orElse(null);
        return categoryFind;
    }
}
