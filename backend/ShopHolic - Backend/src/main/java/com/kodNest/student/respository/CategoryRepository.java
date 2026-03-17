package com.kodNest.student.respository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodNest.student.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
	Optional<Category> findByCategoryName(String categoryName);
}
