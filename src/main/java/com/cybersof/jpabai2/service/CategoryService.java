package com.cybersof.jpabai2.service;


import com.cybersof.jpabai2.dto.request.CreateCategoryRequest;
import com.cybersof.jpabai2.dto.request.UpdateCategoryRequest;
import com.cybersof.jpabai2.dto.response.CategoryResponse;
import com.cybersof.jpabai2.dto.response.ProductResponse;
import com.cybersof.jpabai2.entity.CategoryEntity;
import com.cybersof.jpabai2.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;


    public List<CategoryResponse> getCategories() {

        List<CategoryEntity> categories = categoryRepository.findAll();

        List<CategoryResponse> categoriesResponse = new ArrayList<>();

        for (CategoryEntity category : categories) {

            CategoryResponse categoryResponse = new CategoryResponse();
            categoryResponse.setId(category.getId());
            categoryResponse.setName(category.getName());

            List<ProductResponse> products = category.getProducts().stream().map(product -> {
                ProductResponse p = new ProductResponse();
                p.setId(product.getId());
                p.setName(product.getName());
                p.setPrice(product.getPrice());
                p.setCategoryName(category.getName());
                return p;
            }).toList();

            categoryResponse.setProducts(products);

            categoriesResponse.add(categoryResponse);
        }

        return categoriesResponse;
    }


    public CategoryResponse getCategoryWithProducts(Integer categoryId) {

        CategoryEntity category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());

        List<ProductResponse> products = category.getProducts()
                .stream()
                .map(product -> {
                    ProductResponse p = new ProductResponse();
                    p.setId(product.getId());
                    p.setName(product.getName());
                    p.setPrice(product.getPrice());
                    return p;
                })
                .toList();

        response.setProducts(products);

        return response;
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
        CategoryEntity categoryEntity =  categoryRepository.findById(categoryId)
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
