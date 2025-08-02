package com.yowyob.swagger_marketplace.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.yowyob.swagger_marketplace.models.enumeration.PackagingType;
import com.yowyob.swagger_marketplace.models.enumeration.StatusPost;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Builder
public class ProductPostResponse {

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("marchandId")
    private UUID marchandId;

    @JsonProperty("variationId")
    private UUID variationId;

    @JsonProperty("categorieId")
    private UUID categorieId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("longDescription")
    private String longDescription;

    @JsonProperty("shortDescription")
    private String shortDescription;

    @JsonProperty("lifespan")
    private Integer lifespan;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("saleUnit")
    private PackagingType saleUnit;

    @JsonProperty("basePrice")
    private BigDecimal basePrice;

    @JsonProperty("weight")
    private BigDecimal weight;

    @JsonProperty("defaultCurrency")
    private BigDecimal defaultCurrency;

    @JsonProperty("nextAvailableTime")
    private BigDecimal nextAvailableTime;

    @JsonProperty("status")
    private StatusPost status;

    @JsonProperty("expiresAt")
    private LocalDateTime expiresAt;

    @JsonProperty("createAt")
    private LocalDateTime createdAt;

    @JsonProperty("updateAt")
    private LocalDateTime updatedAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getMarchandId() {
        return marchandId;
    }

    public void setMarchandId(UUID marchandId) {
        this.marchandId = marchandId;
    }

    public UUID getVariationId() {
        return variationId;
    }

    public void setVariationId(UUID variationId) {
        this.variationId = variationId;
    }

    public UUID getCategorieId() {
        return categorieId;
    }

    public void setCategorieId(UUID categorieId) {
        this.categorieId = categorieId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLongDescription() {
        return longDescription;
    }

    public void setLongDescription(String longDescription) {
        this.longDescription = longDescription;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public Integer getLifespan() {
        return lifespan;
    }

    public void setLifespan(Integer lifespan) {
        this.lifespan = lifespan;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public PackagingType getSaleUnit() {
        return saleUnit;
    }

    public void setSaleUnit(PackagingType saleUnit) {
        this.saleUnit = saleUnit;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getDefaultCurrency() {
        return defaultCurrency;
    }

    public void setDefaultCurrency(BigDecimal defaultCurrency) {
        this.defaultCurrency = defaultCurrency;
    }

    public BigDecimal getNextAvailableTime() {
        return nextAvailableTime;
    }

    public void setNextAvailableTime(BigDecimal nextAvailableTime) {
        this.nextAvailableTime = nextAvailableTime;
    }

    public StatusPost getStatus() {
        return status;
    }

    public void setStatus(StatusPost status) {
        this.status = status;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
