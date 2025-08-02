package com.yowyob.swagger_marketplace.models;

import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Model {
    private UUID id;

    private UUID createdByUserId;

    private String name;

    private String description;
}
