package com.example.ecapi.fixture;

import com.example.ecapi.entity.Category;

import java.time.Instant;
import java.util.UUID;

public final class CategoryFixture {

    private CategoryFixture(){}

    public static Category category(){
        Category category = new Category();
        category.setName("test-category");
        category.setId(UUID.randomUUID());
        category.setCreatedAt(Instant.now());
        category.setUpdatedAt(Instant.now());
        return category;
    }
}
