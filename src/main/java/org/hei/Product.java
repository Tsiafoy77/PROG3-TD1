package org.hei;

import java.time.Instant;

public class Product {
    public int id;
    public String name;
    private Instant creationDatetime;
    private Category category;

    public Product(int id, String name, Instant creationDatetime, Category category) {
        this.id = id;
        this.name = name;
        this.creationDatetime = creationDatetime;
        this.category = category;
    }

    public Category getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getCategoryName() {
        if (category != null) {
            return category.getName();
        }
        return null;
    }
}