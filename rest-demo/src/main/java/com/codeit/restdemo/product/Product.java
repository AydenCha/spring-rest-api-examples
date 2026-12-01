package com.codeit.restdemo.product;

import java.time.LocalDateTime;

public class Product {

    private final Long id;
    private final String name;
    private final LocalDateTime updatedAt;

    public Product(Long id, String name, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
