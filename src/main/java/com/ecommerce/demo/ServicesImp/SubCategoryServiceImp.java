package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.SubCategoryService;
import com.ecommerce.demo.entity.SubCategory;
import com.ecommerce.demo.repository.SubCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubCategoryServiceImp implements SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;

    public SubCategoryServiceImp(SubCategoryRepository subCategoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public SubCategory save(SubCategory subCategory) {
        SubCategory saved = subCategoryRepository.save(subCategory);
        return saved;
    }

    @Override
    public SubCategory update(SubCategory subCategory, long id) {
        SubCategory subCategoryFind = subCategoryRepository.findById(id).orElse(null);
        subCategoryFind.setName(subCategory.getName());
        subCategoryFind.setCategory(subCategory.getCategory());

        SubCategory update = subCategoryRepository.save(subCategoryFind);
        return update;
    }

    @Override
    public List<SubCategory> findAll() {
        return subCategoryRepository.findAll();
    }

    @Override
    public void delete(long id) {
        SubCategory subCategoryFind = subCategoryRepository.findById(id).orElse(null);
        subCategoryRepository.deleteById(subCategoryFind.getId());
    }

    @Override
    public SubCategory findById(long id) {
        SubCategory subCategoryFind = subCategoryRepository.findById(id).orElse(null);
        return subCategoryFind;
    }
}
