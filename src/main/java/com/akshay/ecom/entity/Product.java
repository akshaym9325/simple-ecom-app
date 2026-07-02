package com.akshay.ecom.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "products")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer prodId;
    private String prodName;
    private BigDecimal prodPrice;
    private String description;
    private String brand;
    private String category;

    private LocalDate releaseDate;
    private boolean available;
    private int quantity;

    @Lob
    private byte[] imageData;
    private String imageType;
    private String imageName;

}
