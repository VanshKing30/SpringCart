package com.example.SpringCart.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringCart.dtos.CreateCategoryRequestDto;
import com.example.SpringCart.dtos.CreateProductRequestDto;
import com.example.SpringCart.schema.Category;
import com.example.SpringCart.schema.Product;
import com.example.SpringCart.services.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    
    private final CategoryService categoryService;

    @GetMapping
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
    }

    @PostMapping
    public Category createCategory(@RequestBody CreateCategoryRequestDto requestDto){
            return categoryService.createCategory(requestDto);
    }
}
