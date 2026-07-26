package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.repository.CategoryRepoitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepoitory categoryRepoitory;

    @Override
    public List<Category> getAllCategory() {
        return categoryRepoitory.findAll();
    }

    @Override
    public void createCategory(Category category) {
        categoryRepoitory.save(category);
    }

    @Override
    public String deleteById(Long categoryId) {
        Category category= categoryRepoitory.findById(categoryId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not found"));

        categoryRepoitory.delete(category);
        return "Category With "+categoryId+" is deleted";
    }

    @Override
    public Category updateCategory(Category category,Long categoryId) {
//        Optional<Category> categories = categoryRepoitory.findById(categoryId);

        Category savedCategory = categoryRepoitory.findById(categoryId)
                .orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not found"));

        category.setCategoryId(categoryId);
        savedCategory = categoryRepoitory.save(category);
        return savedCategory;
    }

}













//Optional<Category> optcategory = categories.stream()
//        .filter(c->c.getCategoryId().equals(categoryId))
//        .findFirst();

//        if(optcategory.isPresent()){
//Category existingCategory = optcategory.get();
//            existingCategory.setCategoryName(category.getCategoryName());
//Category savedCategory = categoryRepoitory.save(existingCategory);
//            return savedCategory;
//        }
//                else throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource Not found to get Updated");













