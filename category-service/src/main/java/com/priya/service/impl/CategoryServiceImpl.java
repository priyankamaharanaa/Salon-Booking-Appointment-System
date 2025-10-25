package com.priya.service.impl;

import com.priya.dto.SalonDTO;
import com.priya.model.Category;
import com.priya.repository.CategoryRepository;
import com.priya.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {


    @Autowired
    private final CategoryRepository categoryRepository;

    @Override
    public Category saveCategory(Category category, SalonDTO salonDTO) {
        Category newCategory = new Category();
        newCategory.setName(category.getName());
        newCategory.setImages(category.getImages());

        // ✅ Always set salonId from SalonDTO, not from request body
        newCategory.setSalonId(salonDTO.getId());

        return categoryRepository.save(newCategory);
    }

    @Override
    public Set<Category> getAllCategoriesBySalon(Long id) {
        return categoryRepository.findBySalonId(id);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new Exception("Category not found with id " + id));
    }

    @Override
    public void deleteCategoryById(Long id, long salonId) throws Exception {
        Category category = getCategoryById(id);

        // ✅ Fix logic: allow deletion only if salonId matches
        if (!category.getSalonId().equals(salonId)) {
            throw new Exception("You don't have permission to delete this category");
        }

        categoryRepository.deleteById(id);
    }
}


