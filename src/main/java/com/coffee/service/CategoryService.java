package com.coffee.service;

import com.coffee.entity.Category;
import com.coffee.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {


    @Autowired
    private CategoryRepo cateRepo;

    public CategoryService(CategoryRepo cateRepo) {
        this.cateRepo = cateRepo;
    }

    public void saveCategory(Category o) {
        cateRepo.save(o);
    }

    public List<Category> getAllCategories() {
        return cateRepo.findAll();
    }

}
