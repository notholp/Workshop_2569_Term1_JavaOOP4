package com.notsonode.store.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Products")
public class Product {
    @Id
    @GeneratedValue

    private Long id;

    private String name;

    private String imamgeUrl;

    private BigDecimal price;

    private  Category category;

    private final LocalDateTime createdAt = LocalDateTime.now();
}
