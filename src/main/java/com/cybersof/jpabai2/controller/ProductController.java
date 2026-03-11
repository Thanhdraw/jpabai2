package com.cybersof.jpabai2.controller;

import com.cybersof.jpabai2.dto.request.CreateProductRequest;
import com.cybersof.jpabai2.dto.request.UpdateProductRequest;
import com.cybersof.jpabai2.dto.response.ProductResponse;
import com.cybersof.jpabai2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.findAllByCategory());
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest createProductRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(createProductRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable int id, @RequestBody UpdateProductRequest updateProductRequest) {
        return ResponseEntity.ok(productService.updateProductById(id, updateProductRequest));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponse>> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return ResponseEntity.ok(productService.getProducts(name, page, size));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<List<ProductResponse>> deleteProductById(@RequestParam int id) {
        productService.deleteProduct(id);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<ProductResponse>> getProductsByCategoryId(@PathVariable int id) {
        return ResponseEntity.ok(productService.getProductsByCategory(id));
    }


}
