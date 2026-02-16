package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.SubCategory;

import java.util.List;

public interface SubCategoryService {

    SubCategory save(SubCategory subCategory);

    SubCategory update(SubCategory subCategory, long id);

    List<SubCategory> findAll();

    void delete(long id);

    SubCategory findById(long id);
}
