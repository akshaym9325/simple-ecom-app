package com.akshay.ecom.controller;

import com.akshay.ecom.entity.Product;
import com.akshay.ecom.response.ApiResponse;
import com.akshay.ecom.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(new ApiResponse<>(200, "Products retrieved successfully", products));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable int id){
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "Product retrieved successfully", product));
    }

    @PostMapping("/products")
    public ResponseEntity<ApiResponse<Product>> addProduct(
            @RequestPart Product product,
            @RequestPart(required = false) MultipartFile imageFile) throws IOException {
        Product product1 = productService.addProduct(product, imageFile);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Product added successfully", product1));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProductById(
            @PathVariable int id,
            @RequestPart Product product,
            @RequestPart(required = false) MultipartFile imageFile ) throws IOException {
        Product updatedProduct = productService.updateProduct(id, product, imageFile);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Product updated successfully", updatedProduct));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse<Product>> deleteProductById(@PathVariable int id){
        productService.deleteProductById(id);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Product deleted successfully", null));
    }

}
