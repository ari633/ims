package com.ari.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ari.inventory.model.Variant;

public interface VariantRepository extends JpaRepository<Variant, Long> {

}
