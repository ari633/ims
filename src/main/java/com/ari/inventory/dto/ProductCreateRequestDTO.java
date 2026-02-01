package com.ari.inventory.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductCreateRequestDTO implements Serializable {

    @NotBlank
    private String name;

    @NotBlank
    private String description;
}
