package com.ari.inventory.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ari.inventory.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT DISTINCT p "
            + "FROM Product p LEFT JOIN p.variants v "
            + "WHERE (COALESCE(:name, '') = '' OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) "
            + "AND (COALESCE(:description, '') = '' OR LOWER(p.description) LIKE LOWER(CONCAT('%', :description, '%'))) "
            + "AND (:variantName IS NULL OR LOWER(v.name) LIKE LOWER(CONCAT('%', :variantName, '%'))) "
            + "AND (:price IS NULL OR v.price = :price) "
            + "AND (:sku IS NULL OR v.sku = :sku) "
            + "AND (:stockQuantity IS NULL OR v.stockQuantity = :stockQuantity)")
    public Page<Product> findProductList(@Param("name") String name, @Param("description") String description,
            @Param("variantName") String variantName, @Param("price") Double price, @Param("sku") String sku,
            @Param("stockQuantity") Integer stockQuantity, Pageable pageable);
}
