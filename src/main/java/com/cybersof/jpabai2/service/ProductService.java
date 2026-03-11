package com.cybersof.jpabai2.service;

import com.cybersof.jpabai2.dto.request.CreateProductRequest;
import com.cybersof.jpabai2.dto.request.UpdateProductRequest;
import com.cybersof.jpabai2.dto.response.ProductResponse;
import com.cybersof.jpabai2.entity.CategoryEntity;
import com.cybersof.jpabai2.entity.ProductEntity;
import com.cybersof.jpabai2.repository.CategoryRepository;
import com.cybersof.jpabai2.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductResponse> findAllByCategory() {
        return productRepository.findAll().stream().map(item -> {
            ProductResponse productResponse = new ProductResponse();
            productResponse.setId(item.getId());
            productResponse.setName(item.getName());
            productResponse.setPrice(item.getPrice());
            productResponse.setCategoryName(item.getCategory().getName());
            return productResponse;
        }).toList();
    }

    public ProductResponse createProduct(CreateProductRequest createProductRequest) {
        ProductEntity productEntity = new ProductEntity();

        CategoryEntity categoryEntity = categoryRepository.findById(createProductRequest.getCategoryId()).orElseThrow(() -> new RuntimeException("Category not found"));

        productEntity.setName(createProductRequest.getName());
        productEntity.setPrice(createProductRequest.getPrice());
        productEntity.setCategory(categoryEntity);
        productRepository.save(productEntity);
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(productEntity.getId());
        productResponse.setName(productEntity.getName());
        productResponse.setPrice(productEntity.getPrice());
        productResponse.setCategoryName(categoryEntity.getName());
        return productResponse;
    }

    public ProductResponse updateProductById(int id, UpdateProductRequest updateProductRequest) {
        ProductEntity productEntity = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        CategoryEntity categoryEntity = categoryRepository.findById(updateProductRequest.getCategoryId()).orElseThrow(() -> new RuntimeException("Category not found"));
        productEntity.setName(updateProductRequest.getName());
        productEntity.setPrice(updateProductRequest.getPrice());
        productEntity.setCategory(categoryEntity);
        productRepository.save(productEntity);
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(productEntity.getId());
        productResponse.setName(productEntity.getName());
        productResponse.setPrice(productEntity.getPrice());
        productResponse.setCategoryName(categoryEntity.getName());
        return productResponse;

    }

    public Page<ProductResponse> getProducts(String name, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<ProductEntity> productPage;

        if (name != null && !name.isEmpty()) {
            productPage = productRepository.findByNameContainingIgnoreCase(name, pageable);
        } else {
            productPage = productRepository.findAll(pageable);
        }

        return productPage.map(item -> {
            ProductResponse response = new ProductResponse();
            response.setId(item.getId());
            response.setName(item.getName());
            response.setPrice(item.getPrice());
            response.setCategoryName(item.getCategory().getName());
            return response;
        });
    }

    public List<ProductResponse> getProductsByCategory(Integer id) {
        List<ProductEntity> productEntities = productRepository.findByCategoryId(id);
        return productEntities.stream().map(product->{
            ProductResponse response = new ProductResponse();
            response.setId(product.getId());
            response.setName(product.getName());
            response.setPrice(product.getPrice());
            response.setCategoryName(product.getCategory().getName());
            return response;
        }).toList();
    }


    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }
}
