package com.controller;

import com.entity.KeyboardPart;
import com.service.ComponentCategoryService;
import com.service.KeyboardPartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/parts")
public class KeyboardPartController {

    @Autowired
    private KeyboardPartService partService;

    @Autowired
    private ComponentCategoryService categoryService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    private static final int PAGE_SIZE = 5;

    @GetMapping
    public String listParts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoryId,
            Model model) {

        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        Page<KeyboardPart> partPage;

        if ((search != null && !search.isEmpty()) || (categoryId != null && categoryId > 0)) {
            String searchTerm = (search != null && !search.isEmpty()) ? search : "";
            Long catId = (categoryId != null && categoryId > 0) ? categoryId : null;
            partPage = partService.searchByPartNameAndCategory(searchTerm, catId, pageable);
            model.addAttribute("search", search);
            model.addAttribute("categoryId", categoryId);
        } else {
            partPage = partService.getAllParts(pageable);
        }

        model.addAttribute("parts", partPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", partPage.getTotalPages());
        model.addAttribute("totalElements", partPage.getTotalElements());
        model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());

        return "parts/list";
    }

    @GetMapping("/create")
    public String createPartForm(Model model) {
        model.addAttribute("part", new KeyboardPart());
        model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
        return "parts/form";
    }

    @PostMapping
    public String savePart(
            @Valid @ModelAttribute("part") KeyboardPart part,
            BindingResult result,
            @RequestParam(value = "file", required = false) MultipartFile file,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
            return "parts/form";
        }

        try {
            // Handle file upload
            if (file != null && !file.isEmpty()) {
                String uploadedFileName = partService.uploadFile(file);
                part.setPartImage(uploadedFileName);
            }

            partService.savePart(part);
            return "redirect:/parts";
        } catch (IOException e) {
            model.addAttribute("error", "Lỗi khi tải file: " + e.getMessage());
            model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
            return "parts/form";
        } catch (Exception e) {
            model.addAttribute("error", "Lỗi khi lưu linh kiện: " + e.getMessage());
            model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
            return "parts/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editPartForm(@PathVariable Long id, Model model) {
        var part = partService.getPartById(id);
        if (part.isPresent()) {
            model.addAttribute("part", part.get());
            model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
            return "parts/form";
        }
        return "redirect:/parts";
    }

    @PostMapping("/{id}")
    public String updatePart(
            @PathVariable Long id,
            @Valid @ModelAttribute("part") KeyboardPart part,
            BindingResult result,
            @RequestParam(value = "file", required = false) MultipartFile file,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
            return "parts/form";
        }

        try {
            var existing = partService.getPartById(id);
            if (existing.isPresent()) {
                KeyboardPart existingPart = existing.get();

                // Handle file upload
                if (file != null && !file.isEmpty()) {
                    String uploadedFileName = partService.uploadFile(file);
                    part.setPartImage(uploadedFileName);
                } else {
                    // Keep existing image if no new file is uploaded
                    part.setPartImage(existingPart.getPartImage());
                }

                part.setId(id);
                partService.savePart(part);
            }
            return "redirect:/parts";
        } catch (IOException e) {
            model.addAttribute("error", "Lỗi khi tải file: " + e.getMessage());
            model.addAttribute("categories", categoryService.getAllCategoriesForDropdown());
            return "parts/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String deletePart(@PathVariable Long id) {
        partService.deletePartById(id);
        return "redirect:/parts";
    }
}

