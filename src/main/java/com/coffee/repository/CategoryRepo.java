package com.coffee.repository;

import com.coffee.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CategoryRepo extends JpaRepository<Category, Long> {
    public List<Category> findCategoriesByNameContainingIgnoreCase(String name);  //where Name like '%ng%'

}
