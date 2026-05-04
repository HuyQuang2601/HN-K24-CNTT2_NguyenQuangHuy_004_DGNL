package com.controller;

import com.entity.ComponentCategory;
import com.service.ComponentCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class ComponentCategoryController {

    @Autowired
    private ComponentCategoryService categoryService;

    private static final int PAGE_SIZE = 5;

    @GetMapping
    public String listCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String search,
            Model model) {

        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        Page<ComponentCategory> categoryPage;

        if (search != null && !search.isEmpty()) {
            categoryPage = categoryService.searchByName(search, pageable);
            model.addAttribute("search", search);
        } else {
            categoryPage = categoryService.getAllCategories(pageable);
        }

        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", categoryPage.getTotalPages());
        model.addAttribute("totalElements", categoryPage.getTotalElements());

        return "categories/list";
    }

    @GetMapping("/create")
    public String createCategoryForm(Model model) {
        model.addAttribute("category", new ComponentCategory());
        return "categories/form";
    }

    @PostMapping
    public String saveCategory(
            @Valid @ModelAttribute("category") ComponentCategory category,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "categories/form";
        }

        try {
            categoryService.saveCategory(category);
            return "redirect:/categories";
        } catch (Exception e) {
            model.addAttribute("error", "Lỗi khi lưu danh mục: " + e.getMessage());
            return "categories/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editCategoryForm(@PathVariable Long id, Model model) {
        var category = categoryService.getCategoryById(id);
        if (category.isPresent()) {
            model.addAttribute("category", category.get());
            return "categories/form";
        }
        return "redirect:/categories";
    }

    @PostMapping("/{id}")
    public String updateCategory(
            @PathVariable Long id,
            @Valid @ModelAttribute("category") ComponentCategory category,
            BindingResult result) {

        if (result.hasErrors()) {
            return "categories/form";
        }

        var existing = categoryService.getCategoryById(id);
        if (existing.isPresent()) {
            category.setId(id);
            categoryService.saveCategory(category);
        }

        return "redirect:/categories";
    }

    @PostMapping("/{id}/delete")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategoryById(id);
        return "redirect:/categories";
    }
}

