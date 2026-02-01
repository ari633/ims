package com.ari.inventory.config;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ari.inventory.model.Product;
import com.ari.inventory.model.Variant;
import com.ari.inventory.repository.ProductRepository;
import com.ari.inventory.repository.VariantRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final VariantRepository variantRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            seedData();
        }
    }

    private void seedData() {
        // Product 1: Smartphone
        Product phone = new Product();
        phone.setName("Smartphone X");
        phone.setDescription("High-end flagship phone with AI features");

        Variant v1 = new Variant();
        v1.setName("Smartphone X - Midnight Blue");
        v1.setSku("PHONE-X-BLU");
        v1.setPrice(999.00);
        v1.setStockQuantity(50);
        v1.setProduct(phone);

        Variant v2 = new Variant();
        v2.setName("Smartphone X - Silver");
        v2.setSku("PHONE-X-SIL");
        v2.setPrice(999.00);
        v2.setStockQuantity(30);
        v2.setProduct(phone);

        phone.setVariants(Arrays.asList(v1, v2));
        productRepository.save(phone);

        // Product 2: Laptop
        Product laptop = new Product();
        laptop.setName("Pro Laptop 14");
        laptop.setDescription("Powerful laptop for creators");

        Variant v3 = new Variant();
        v3.setName("Pro Laptop 14 - M2");
        v3.setSku("LAP-PRO-14");
        v3.setPrice(1999.00);
        v3.setStockQuantity(10);
        v3.setProduct(laptop);

        laptop.setVariants(Arrays.asList(v3));
        productRepository.save(laptop);

        // Product 3: Headphones (No Variant initially, to test that case)
        Product headphones = new Product();
        headphones.setName("Noise Cancelling Headphones");
        headphones.setDescription("Best in class ANC");
        productRepository.save(headphones);

        System.out.println("Sample data seeded!");
    }
}
