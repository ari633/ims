package com.ari.inventory.dto;

import java.io.Serializable;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VariantCreateRequestDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank
    private String name;

    @NotNull
    @Min(0)
    private Double price;

    @NotBlank
    private String sku;

    @NotNull
    @Min(0)
    private Integer stockQuantity;
}
