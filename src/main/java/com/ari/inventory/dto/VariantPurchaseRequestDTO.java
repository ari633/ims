package com.ari.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VariantPurchaseRequestDTO {

    @NotBlank
    private Long variantId;

    @NotBlank
    private Integer quantity;
}
