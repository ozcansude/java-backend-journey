package com.ozcansude.jpabasics.service;


import com.ozcansude.jpabasics.model.Category;
import com.ozcansude.jpabasics.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

public class CategoryService {
    private CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    public Category addCategory(Category category){
        if(category.getName() == null || category.getName().isBlank()){
            throw new IllegalArgumentException("Category cannot be empty.");
        }
        return categoryRepository.save(category);
    }
    public Category getCategoryById(Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow();
        return category;
    }
    public List<Category> getAllCategories(){
        List<Category> categories = categoryRepository.findAll();
        return categories;
    }

}
