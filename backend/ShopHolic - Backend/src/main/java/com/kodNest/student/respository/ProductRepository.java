package com.kodNest.student.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kodNest.student.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	List<Product> findByCategory_CategoryId(Integer categoryId);

}
