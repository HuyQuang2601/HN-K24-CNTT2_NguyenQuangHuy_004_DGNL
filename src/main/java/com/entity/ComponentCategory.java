package com.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "component_category")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "keyboardParts")
public class ComponentCategory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Tên loại linh kiện không được để trống")
    @Size(min = 5, max = 100, message = "Tên loại linh kiện phải từ 5-100 ký tự")
    @Column(unique = true, nullable = false)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<KeyboardPart> keyboardParts = new ArrayList<>();
}

