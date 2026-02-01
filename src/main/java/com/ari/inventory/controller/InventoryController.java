package com.ari.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ari.inventory.dto.ApiResponseDTO;
import com.ari.inventory.dto.ProductCreateRequestDTO;
import com.ari.inventory.dto.ProductListResponseDTO;
import com.ari.inventory.dto.ResultPageResponseDTO;
import com.ari.inventory.dto.VariantCreateRequestDTO;
import com.ari.inventory.dto.VariantPurchaseRequestDTO;
import com.ari.inventory.model.Product;
import com.ari.inventory.model.Variant;
import com.ari.inventory.service.InventoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    /**
     * Create a new product
     * 
     * @param product
     * @return
     */
    @PostMapping("/products")
    public ResponseEntity<ApiResponseDTO<Product>> createProduct(@RequestBody @Valid ProductCreateRequestDTO product) {
        return ResponseEntity.ok(ApiResponseDTO.success(inventoryService.createProduct(product)));
    }

    /**
     * Get all products
     * 
     * @param page
     * @param limit
     * @param sortBy
     * @param direction
     * @param name
     * @param description
     * @param variantName
     * @param price
     * @param sku
     * @param stockQuantity
     * @return
     */
    @GetMapping("/products")
    public ResponseEntity<ApiResponseDTO<ResultPageResponseDTO<ProductListResponseDTO>>> getAllProducts(
            @RequestParam(name = "page", defaultValue = "0") Integer page,
            @RequestParam(name = "limit", defaultValue = "10") Integer limit,
            @RequestParam(name = "sortBy", defaultValue = "id") String sortBy,
            @RequestParam(name = "direction", defaultValue = "asc") String direction,
            @RequestParam(name = "name", defaultValue = "") String name,
            @RequestParam(name = "description", defaultValue = "") String description,
            @RequestParam(name = "variantName", required = false) String variantName,
            @RequestParam(name = "price", required = false) Double price,
            @RequestParam(name = "sku", required = false) String sku,
            @RequestParam(name = "stockQuantity", required = false) Integer stockQuantity) {
        ResultPageResponseDTO<ProductListResponseDTO> result = inventoryService.getAllProducts(page, limit, sortBy,
                direction, name,
                description, variantName, price, sku, stockQuantity);
        return ResponseEntity.ok().body(ApiResponseDTO.success(result));
    }

    /**
     * Get a product
     * 
     * @param productId
     * @return
     */
    @GetMapping("/products/{productId}")
    public ResponseEntity<ApiResponseDTO<Product>> getProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(ApiResponseDTO.success(inventoryService.getProduct(productId)));
    }

    /**
     * Update a product
     * 
     * @param productId
     * @param product
     * @return
     */
    @PutMapping("/products/{productId}")
    public ResponseEntity<ApiResponseDTO<Product>> updateProduct(@PathVariable Long productId,
            @RequestBody @Valid ProductCreateRequestDTO productCreateRequestDTO) {
        return ResponseEntity
                .ok(ApiResponseDTO.success(inventoryService.updateProduct(productId, productCreateRequestDTO)));
    }

    /**
     * Add a variant to a product
     * 
     * @param productId
     * @param variant
     * @return
     */
    @PostMapping("/products/{productId}/variants")
    public ResponseEntity<ApiResponseDTO<Variant>> addVariantToProduct(@PathVariable Long productId,
            @RequestBody @Valid VariantCreateRequestDTO variantCreateRequestDTO) {
        return ResponseEntity
                .ok(ApiResponseDTO.success(inventoryService.addVariantToProduct(productId, variantCreateRequestDTO)));
    }

    /**
     * Update variant
     * 
     * @param variantId
     * @param variant
     * @return
     */
    @PutMapping("/variants/{variantId}")
    public ResponseEntity<ApiResponseDTO<Variant>> updateVariant(@PathVariable Long variantId,
            @RequestBody @Valid VariantCreateRequestDTO variantCreateRequestDTO) {
        return ResponseEntity
                .ok(ApiResponseDTO.success(inventoryService.updateVariant(variantId, variantCreateRequestDTO)));
    }

    /**
     * Purchase a variant
     * 
     * @param variantPurchaseRequestDTO
     * @return
     */
    @PostMapping("/variants/purchase")
    public ResponseEntity<ApiResponseDTO<String>> purchaseVariant(
            @RequestBody VariantPurchaseRequestDTO variantPurchaseRequestDTO) {
        try {
            inventoryService.purchaseVariant(variantPurchaseRequestDTO.getVariantId(),
                    variantPurchaseRequestDTO.getQuantity());
            return ResponseEntity.ok(ApiResponseDTO.success(null, "Purchase successful"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponseDTO.error("Purchase failed: " + e.getMessage()));
        }
    }

    /**
     * Get all variants
     * 
     * @return
     */
    @GetMapping("/variants")
    public ResponseEntity<ApiResponseDTO<List<Variant>>> getAllVariants() {

        return ResponseEntity.ok(ApiResponseDTO.success(inventoryService.getAllVariants()));
    }

    /**
     * Ping the server
     * 
     * @return
     */
    @GetMapping("/ping")
    public ResponseEntity<ApiResponseDTO<String>> ping() {
        return ResponseEntity.ok(ApiResponseDTO.success("pong"));
    }

}
