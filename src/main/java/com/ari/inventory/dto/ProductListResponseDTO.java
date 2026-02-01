package com.ari.inventory.dto;

import java.util.List;

import com.ari.inventory.model.Variant;

import lombok.Data;

@Data
public class ProductListResponseDTO {
    private Long id;
    private String name;
    private String description;
    private List<Variant> variants;
}
