package com.ari.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDTO<T> {
    private String status;
    private T data;
    private String message;

    public static <T> ApiResponseDTO<T> success(T data) {
        return new ApiResponseDTO<>("ok", data, null);
    }

    public static <T> ApiResponseDTO<T> success(T data, String message) {
        return new ApiResponseDTO<>("ok", data, message);
    }

    public static <T> ApiResponseDTO<T> error(String message) {
        return new ApiResponseDTO<>("error", null, message);
    }
}
