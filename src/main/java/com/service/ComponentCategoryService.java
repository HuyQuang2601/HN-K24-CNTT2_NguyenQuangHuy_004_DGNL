package com.service;

import com.entity.ComponentCategory;
import com.repository.ComponentCategoryRepository;
import com.repository.KeyboardPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ComponentCategoryService {

    @Autowired
    private ComponentCategoryRepository categoryRepository;

    @Autowired
    private KeyboardPartRepository partRepository;

    public Page<ComponentCategory> getAllCategories(Pageable pageable) {
        return categoryRepository.findAll(pageable);
    }

    public Optional<ComponentCategory> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public ComponentCategory saveCategory(ComponentCategory category) {
        return categoryRepository.save(category);
    }

    public Page<ComponentCategory> searchByName(String keyword, Pageable pageable) {
        return categoryRepository.searchByName(keyword, pageable);
    }

    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }

    public Optional<ComponentCategory> findByName(String name) {
        return categoryRepository.findByName(name);
    }

    @Transactional
    public void deleteCategoryById(Long id) {
        Optional<ComponentCategory> categoryOpt = categoryRepository.findById(id);
        if (categoryOpt.isPresent()) {
            ComponentCategory category = categoryOpt.get();
            // Set all KeyboardPart's category to null instead of deleting
            partRepository.findByCategory(category).forEach(part -> {
                part.setCategory(null);
                partRepository.save(part);
            });
            // Then delete the category
            categoryRepository.delete(category);
        }
    }

    public List<ComponentCategory> getAllCategoriesForDropdown() {
        return categoryRepository.findAll();
    }
}

