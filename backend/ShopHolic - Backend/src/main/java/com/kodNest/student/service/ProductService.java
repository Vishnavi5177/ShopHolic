package com.kodNest.student.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kodNest.student.entity.Category;
import com.kodNest.student.entity.Product;
import com.kodNest.student.entity.ProductImage;
import com.kodNest.student.respository.CategoryRepository;
import com.kodNest.student.respository.ProductImageRepository;
import com.kodNest.student.respository.ProductRepository;

@Service

public class ProductService {

@Autowired

private ProductRepository productRepository;

@Autowired

private ProductImageRepository productimageRepository;

@Autowired

private CategoryRepository categoryRepository;

public List<Product> getProductsByCategory(String categoryName) {

if (categoryName != null && !categoryName.isEmpty()) {

Optional<Category> categoryOpt = categoryRepository.findByCategoryName(categoryName);

if (categoryOpt.isPresent()) {

Category category = categoryOpt.get();

return productRepository.findByCategory_CategoryId(category.getCategoryId());

} else {

throw new RuntimeException("Category not found");

}

} else {

return productRepository.findAll();

}

}

public List<String> getProductimages (Integer productid) {

List<ProductImage> productimages =

productimageRepository.findByProduct_ProductId(productid);

List<String> imageUrls = new ArrayList<>();

for (ProductImage image: productimages) {

imageUrls.add(image.getImage_url());

}

return imageUrls;

}
}