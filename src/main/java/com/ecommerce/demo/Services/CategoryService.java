package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.Category;

import java.util.List;

public interface CategoryService {

    Category save(Category category);

    Category update(Category category, long id);

    List<Category> findAll();

    void delete(long id);

    Category findById(long id);
}
