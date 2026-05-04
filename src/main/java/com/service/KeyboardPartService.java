package com.service;

import com.entity.KeyboardPart;
import com.repository.KeyboardPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.UUID;

@Service
public class KeyboardPartService {

    @Autowired
    private KeyboardPartRepository partRepository;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public Page<KeyboardPart> getAllParts(Pageable pageable) {
        return partRepository.findAll(pageable);
    }

    public Optional<KeyboardPart> getPartById(Long id) {
        return partRepository.findById(id);
    }

    public KeyboardPart savePart(KeyboardPart part) {
        return partRepository.save(part);
    }

    public Page<KeyboardPart> searchByPartName(String keyword, Pageable pageable) {
        return partRepository.searchByPartName(keyword, pageable);
    }

    public Page<KeyboardPart> searchByPartNameAndCategory(String keyword, Long categoryId, Pageable pageable) {
        return partRepository.searchByPartNameAndCategory(keyword, categoryId, pageable);
    }

    public void deletePartById(Long id) {
        partRepository.deleteById(id);
    }

    public String uploadFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return null;
        }

        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate unique filename using UUID + current time
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID() + "_" + System.currentTimeMillis() + fileExtension;

        // Save file
        Path filePath = uploadPath.resolve(newFilename);
        Files.write(filePath, file.getBytes());

        return newFilename;
    }
}

