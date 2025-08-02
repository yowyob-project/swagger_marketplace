package com.yowyob.swagger_marketplace.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Media implements Serializable{
@Serial
	private static final long serialVersionUID = 1L;

	private UUID id;

	private UUID targetId;

	private String name;

	private String realName;

	private Long size;

	private String fileType;

	private boolean isPrimary;
}