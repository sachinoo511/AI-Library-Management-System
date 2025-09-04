package com.pineaster.lms.service;

import com.pineaster.lms.entity.Category;
import com.pineaster.lms.Recommendation.repo.CategoryReo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private CategoryReo categoryReo;

    @Autowired
    public CategoryService(CategoryReo categoryReo){
        this.categoryReo = categoryReo;

    }

    public List<Category> getAllCategory(){

        return  categoryReo.findAll();

    }

    public Category getCategoryById(int id){
        return  categoryReo.findById(id).orElseThrow(() -> new RuntimeException("Given id is incorrect"));

    }

    public Category saveAndUpdate(Category Category){

        return categoryReo.save(Category);
    }

    public void deleteById(int id){

        categoryReo.findById(id).orElseThrow(() ->new  RuntimeException("Given id is not correct"));

        categoryReo.deleteById(id);

    }
}
