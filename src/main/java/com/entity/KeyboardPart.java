package com.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "keyboard_part")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KeyboardPart {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Tên linh kiện không được để trống")
    @Size(min = 5, max = 150, message = "Tên linh kiện phải từ 5-150 ký tự")
    @Column(nullable = false)
    private String partName;
    
    @NotBlank(message = "Nhà sản xuất không được để trống")
    private String manufacturer;
    
    @Positive(message = "Giá phải là số dương")
    @NotNull(message = "Giá không được để trống")
    private Double price;
    
    @PastOrPresent(message = "Ngày phát hành không được là ngày trong tương lai")
    private LocalDate releaseDate;
    
    @Column(length = 500)
    private String partImage;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ComponentCategory category;
    
    @Column(columnDefinition = "boolean default true")
    private Boolean inStock = true;
}
