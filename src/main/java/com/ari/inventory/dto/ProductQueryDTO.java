package com.ari.inventory.dto;

import java.io.Serializable;
import java.util.List;

import com.ari.inventory.model.Variant;

import lombok.Data;

@Data
public class ProductQueryDTO implements Serializable {
    private static final long serialVersionUID = 6142532614182780351L;

    private Long id;
    private String name;
    private String description;
    private List<Variant> variants;
}
