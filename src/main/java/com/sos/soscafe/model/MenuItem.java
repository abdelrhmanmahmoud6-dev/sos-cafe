package com.sos.soscafe.model;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    private String id; // الـ IDs اللي دخلناها (P001, P002...)

    @Column(nullable = false)
    private String title; // اسم المنتج (شاي، قهوة...)

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal price; // السعر اللي الأدمن هيتحكم فيه

    @Column(nullable = false)
    private String category; // القسم (HOT_DRENK, HOT_COFFEE...)

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_available")
    private boolean available = true;

    // الـ Getters والـ Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
