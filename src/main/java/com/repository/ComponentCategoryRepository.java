package com.repository;

import com.entity.ComponentCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ComponentCategoryRepository extends JpaRepository<ComponentCategory, Long> {
    Optional<ComponentCategory> findByName(String name);

    @Query("SELECT c FROM ComponentCategory c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', ?1, '%'))")
    Page<ComponentCategory> searchByName(String keyword, Pageable pageable);

    boolean existsByName(String name);
}

