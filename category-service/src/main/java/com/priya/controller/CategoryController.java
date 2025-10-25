package com.priya.controller;

import com.priya.model.Category;
import com.priya.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

//    @GetMapping("/salon/{id}")
//    public ResponseEntity<Set<Category>> getCategoriesBySalon(@PathVariable Long id){
//
//        Set<Category> categories = categoryService.getAllCategoriesBySalon(id);
//        return  ResponseEntity.ok(categories);
//    }
//
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) throws Exception {
//
//        Category categories = categoryService.getCategoryById(id);
//        return  ResponseEntity.ok(categories);
//    }

    // ✅ Get all categories of a salon
    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<Category>> getCategoriesBySalon(@PathVariable Long salonId) {
        Set<Category> categories = categoryService.getAllCategoriesBySalon(salonId);
        return ResponseEntity.ok(categories);
    }

    // ✅ Get category by category id only
    @GetMapping("/{categoryId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long categoryId) throws Exception {
        Category category = categoryService.getCategoryById(categoryId);
        return ResponseEntity.ok(category);
    }

    // ✅ Get category by salonId + categoryId (your case: only 102 under salon 1)
    @GetMapping("/salon/{salonId}/category/{categoryId}")
    public ResponseEntity<Category> getCategoryBySalonAndCategoryId(
            @PathVariable Long salonId,
            @PathVariable Long categoryId) throws Exception {

        Category category = categoryService.getCategoryById(categoryId);

        if (!category.getSalonId().equals(salonId)) {
            throw new Exception("Category not found for this salon");
        }

        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/salon/{salonId}/category/{categoryId}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable Long salonId,
            @PathVariable Long categoryId) throws Exception {

        categoryService.deleteCategoryById(categoryId, salonId);

        return ResponseEntity.ok("Category deleted successfully");
    }
}
