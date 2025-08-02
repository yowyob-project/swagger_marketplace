package com.yowyob.swagger_marketplace.models;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProductBrand {
    private UUID id;

    private String name;

    private String description;

    private String brandCode;

    private UUID brandImageId;

    private UUID createdByUserId;

    private String notes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
