package com.example.finallexam.model;

public class WishlistItem {
    private long id;
    private long userId;
    private long productId;
    private Product product;
    private String createdAt;

    public WishlistItem() {
    }

    public WishlistItem(long id, long userId, long productId, Product product, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.productId = productId;
        this.product = product;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
