package com.ecommerce.config;

import com.ecommerce.model.Product;
import com.ecommerce.model.User;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Only add sample data if the database is empty
        if (productRepository.count() == 0) {
            productRepository.save(new Product(
                    "Wireless Headphones",
                    "High-quality wireless headphones with noise cancellation",
                    new BigDecimal("99.99"),
                    15,
                    "https://via.placeholder.com/300"
            ));

            productRepository.save(new Product(
                    "Smart Watch",
                    "Feature-rich smartwatch with health tracking",
                    new BigDecimal("199.99"),
                    8,
                    "https://via.placeholder.com/300"
            ));

            productRepository.save(new Product(
                    "Laptop Backpack",
                    "Durable backpack designed for laptops and accessories",
                    new BigDecimal("49.99"),
                    25,
                    "https://via.placeholder.com/300"
            ));

            productRepository.save(new Product(
                    "Bluetooth Speaker",
                    "Portable bluetooth speaker with excellent sound quality",
                    new BigDecimal("79.99"),
                    12,
                    "https://via.placeholder.com/300"
            ));

            productRepository.save(new Product(
                    "USB-C Cable",
                    "Fast charging USB-C cable for all your devices",
                    new BigDecimal("19.99"),
                    50,
                    "https://via.placeholder.com/300"
            ));

            productRepository.save(new Product(
                    "Wireless Mouse",
                    "Ergonomic wireless mouse with long battery life",
                    new BigDecimal("39.99"),
                    30,
                    "https://via.placeholder.com/300"
            ));

            System.out.println("Sample products added to database!");
        }

        // Create admin user if not exists
        if (!userRepository.existsByEmail("admin@shopmart.com")) {
            User admin = new User(
                    "admin@shopmart.com",
                    passwordEncoder.encode("admin123"),
                    "Admin",
                    "User"
            );
            admin.setRole(User.UserRole.ADMIN);
            userRepository.save(admin);
            System.out.println("Admin user created: admin@shopmart.com / admin123");
        }
    }
}