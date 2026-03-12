package com.gt.produits;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ProduitsApplication — Main Entry Point
 *
 * @SpringBootApplication combines:
 *   @Configuration      → marks this as a Spring config class
 *   @EnableAutoConfiguration → tells Spring Boot to auto-configure based on dependencies
 *   @ComponentScan      → scans com.gt.produits and sub-packages for Spring Beans
 */
@SpringBootApplication
public class ProduitsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProduitsApplication.class, args);
    }
}
