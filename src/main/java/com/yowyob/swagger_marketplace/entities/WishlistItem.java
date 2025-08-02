package com.yowyob.swagger_marketplace.entities;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class WishlistItem {
    private UUID wishlistId;

    private UUID id;

    private UUID productId;

    private LocalDateTime addedAt;

    public UUID getWishlistId() {
        return wishlistId;
    }

    public void setWishlistId(UUID wishlistId) {
        this.wishlistId = wishlistId;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
}