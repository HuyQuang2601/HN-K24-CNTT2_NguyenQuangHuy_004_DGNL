package com.repository;

import com.entity.KeyboardPart;
import com.entity.ComponentCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KeyboardPartRepository extends JpaRepository<KeyboardPart, Long> {

    Page<KeyboardPart> findAll(Pageable pageable);

    Page<KeyboardPart> findByCategory(ComponentCategory category, Pageable pageable);

    @Query("SELECT k FROM KeyboardPart k WHERE LOWER(k.partName) LIKE LOWER(CONCAT('%', ?1, '%'))")
    Page<KeyboardPart> searchByPartName(String partName, Pageable pageable);

    @Query("SELECT k FROM KeyboardPart k WHERE LOWER(k.partName) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "AND (:categoryId IS NULL OR k.category.id = :categoryId)")
    Page<KeyboardPart> searchByPartNameAndCategory(
        @Param("keyword") String keyword,
        @Param("categoryId") Long categoryId,
        Pageable pageable
    );

    List<KeyboardPart> findByCategory(ComponentCategory category);
}

