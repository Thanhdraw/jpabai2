package com.cybersof.jpabai2.service;


import com.cybersof.jpabai2.dto.request.CreateCategoryRequest;
import com.cybersof.jpabai2.dto.request.UpdateCategoryRequest;
import com.cybersof.jpabai2.dto.response.CategoryResponse;
import com.cybersof.jpabai2.dto.response.ProductResponse;
import com.cybersof.jpabai2.entity.CategoryEntity;
import com.cybersof.jpabai2.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;



import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public List<CategoryResponse> getCategories() {
        List<CategoryEntity> categoryEntities = categoryRepository.findAll();
        return categoryEntities.stream().map(categoryEntity -> {
            CategoryResponse categoryResponse = new CategoryResponse();
            categoryResponse.setId(categoryEntity.getId());
            categoryResponse.setName(categoryEntity.getName());
            List<ProductResponse> productResponses = categoryEntity.getProducts().stream().map(productEntity -> {
                ProductResponse productResponse = new ProductResponse();
                productResponse.setId(productEntity.getId());
                productResponse.setName(productEntity.getName());
                productResponse.setPrice(productEntity.getPrice());
                productResponse.setCategoryName(categoryEntity.getName());
                return productResponse;
            }).toList();
            categoryResponse.setProducts(productResponses);
            return categoryResponse;
        }).toList();
    }


    public CategoryResponse getCategoryWithProducts(Integer categoryId) {
        CategoryEntity categoryEntity = categoryRepository.findById(categoryId).orElse(null);
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(categoryEntity.getId());
        categoryResponse.setName(categoryEntity.getName());
        List<ProductResponse> productResponses = categoryEntity.getProducts().stream().map(productEntity -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(productEntity.getId());
            productResponse.setName(productEntity.getName());
            productResponse.setPrice(productEntity.getPrice());
            productResponse.setCategoryName(categoryEntity.getName());
            return productResponse;
        }).toList();
        categoryResponse.setProducts(productResponses);
        return categoryResponse;
    }

    public CategoryResponse createCategory(CreateCategoryRequest createCategoryRequest) {
        CategoryEntity category = new CategoryEntity();
        category.setName(createCategoryRequest.getName());
        categoryRepository.save(category);
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        return response;
    }

    public CategoryResponse updateCategory(int categoryId, UpdateCategoryRequest updateCategoryRequest) {
        CategoryEntity categoryEntity = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        categoryEntity.setName(updateCategoryRequest.getName());
        categoryRepository.save(categoryEntity);
        CategoryResponse response = new CategoryResponse();
        response.setId(categoryEntity.getId());
        response.setName(categoryEntity.getName());
        return response;
    }


    public void deleteCategory(int categoryId) {
        categoryRepository.deleteById(categoryId);
    }


}
