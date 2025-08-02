package com.yowyob.swagger_marketplace.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Organisation {
    private UUID id;

    private String name;

    private String description;

    private boolean transferable;
}