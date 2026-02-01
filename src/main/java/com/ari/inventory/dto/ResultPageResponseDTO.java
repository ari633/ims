package com.ari.inventory.dto;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

@Data
public class ResultPageResponseDTO<T> implements Serializable {
    private static final long serialVersionUID = 6142532614182780351L;

    private List<T> result;
    private Integer pages;
    private Long elements;
}
