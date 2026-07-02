package com.akshay.ecom.service;

import com.akshay.ecom.entity.Product;
import com.akshay.ecom.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(int id) {
        return productRepository.findById(id).orElse(new Product());
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
        }
        return productRepository.save(product);
    }

    public Product updateProduct(int id, Product productDetails, MultipartFile imageFile) throws IOException {
        Product product = productRepository.findById(id).get();

        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
        }

        product.setProdName(productDetails.getProdName());
        product.setProdPrice(productDetails.getProdPrice());
        product.setDescription(productDetails.getDescription());
        product.setBrand(productDetails.getBrand());
        product.setCategory(productDetails.getCategory());
        product.setReleaseDate(productDetails.getReleaseDate());
        product.setAvailable(productDetails.isAvailable());
        product.setQuantity(productDetails.getQuantity());

        return productRepository.save(product);

    }

    public void deleteProductById(int id) {
        productRepository.deleteById(id);
    }

}
