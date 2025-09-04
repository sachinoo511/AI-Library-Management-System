package com.pineaster.lms.controller;

import com.pineaster.lms.entity.Category;
import com.pineaster.lms.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/category")
public class CategoryController {

    @Autowired
    public CategoryService categoryService;

    @GetMapping
    public List<Category> listCategory() {
        return categoryService.getAllCategory();
    }

    @GetMapping("/{id}")
    public Category getCategory(@PathVariable int id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category saveCategory(@RequestBody Category category) {
        return categoryService.saveAndUpdate(category);
    }

    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category) {
        Category existCategory = categoryService.getCategoryById(id);
        if (existCategory == null) {
            return null; // Alternatively, you could throw an exception
        }
        category.setId(id);
        return categoryService.saveAndUpdate(category);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable int id) {
        categoryService.deleteById(id);
    }
}
