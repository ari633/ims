package com.ari.inventory.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ari.inventory.dto.ProductCreateRequestDTO;
import com.ari.inventory.dto.ProductListResponseDTO;
import com.ari.inventory.dto.ResultPageResponseDTO;
import com.ari.inventory.dto.VariantCreateRequestDTO;
import com.ari.inventory.model.Product;
import com.ari.inventory.model.Variant;
import com.ari.inventory.repository.ProductRepository;
import com.ari.inventory.repository.VariantRepository;

import util.PaginationUtil;

@Service
public class InventoryService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VariantRepository variantRepository;

    /**
     * Create a new product
     * 
     * @param product
     * @return Product
     */
    public Product createProduct(ProductCreateRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        return productRepository.save(product);
    }

    /**
     * Update a product
     * 
     * @param productId
     * @param product
     * @return Product
     */
    public Product updateProduct(Long productId, ProductCreateRequestDTO dto) {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existingProduct.setName(dto.getName());
        existingProduct.setDescription(dto.getDescription());
        return productRepository.save(existingProduct);
    }

    /**
     * Get a product
     * 
     * @param productId
     * @return Product
     */
    public Product getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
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
     * @return ResultPageResponseDTO<ProductListResponseDTO>
     */
    public ResultPageResponseDTO<ProductListResponseDTO> getAllProducts(
            Integer page, Integer limit, String sortBy, String direction, String name, String description,
            String variantName, Double price, String sku, Integer stockQuantity) {

        Sort sort = Sort.by(new Sort.Order(PaginationUtil.getSortBy(direction), sortBy));
        Pageable pageable = PageRequest.of(page, limit, sort);

        Page<Product> products = productRepository.findProductList(name, description, variantName, price, sku,
                stockQuantity, pageable);

        List<ProductListResponseDTO> dtos = products.stream().map(product -> {
            ProductListResponseDTO dto = new ProductListResponseDTO();
            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setDescription(product.getDescription());
            dto.setVariants(product.getVariants());
            return dto;
        }).collect(Collectors.toList());
        return PaginationUtil.createResultPageDTO(dtos, products.getTotalElements(), products.getTotalPages());
    }

    /**
     * Get all variants
     * 
     * @return List<Variant>
     */
    public List<Variant> getAllVariants() {
        return variantRepository.findAll();
    }

    /**
     * Add a variant to a product
     * 
     * @param productId
     * @param variant
     * @return Variant
     */
    public Variant addVariantToProduct(Long productId, VariantCreateRequestDTO dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Variant variant = new Variant();
        variant.setName(dto.getName());
        variant.setPrice(dto.getPrice());
        variant.setSku(dto.getSku());
        variant.setStockQuantity(dto.getStockQuantity());
        variant.setProduct(product);
        return variantRepository.save(variant);
    }

    /**
     * Update a variant
     * 
     * @param variantId
     * @param variant
     * @return Variant
     */
    public Variant updateVariant(Long variantId, VariantCreateRequestDTO dto) {
        Variant existingVariant = variantRepository.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));
        existingVariant.setName(dto.getName());
        existingVariant.setPrice(dto.getPrice());
        existingVariant.setSku(dto.getSku());
        existingVariant.setStockQuantity(dto.getStockQuantity());
        return variantRepository.save(existingVariant);
    }

    /**
     * Purchase a variant
     * 
     * @param variantId
     * @param quantity
     * @return Variant
     */
    @Transactional
    public Variant purchaseVariant(Long variantId, Integer quantity) {
        Variant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));
        if (variant.getStockQuantity() < quantity) {
            throw new RuntimeException("Not enough stock");
        }
        variant.setStockQuantity(variant.getStockQuantity() - quantity);
        return variantRepository.save(variant);
    }
}
