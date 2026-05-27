package com.re.hackathong.ss4.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    static class Product {

        private String productId;
        private String productName;
        private double price;

        public Product() {
        }

        public Product(String productId,
                       String productName,
                       double price) {

            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    // Fake database
    private List<Product> products = new ArrayList<>();

    public ProductController() {

        products.add(new Product(
                "P001",
                "Laptop",
                1500));

        products.add(new Product(
                "P002",
                "Mouse",
                25));
    }

    // =========================
    // UPDATE PRODUCT
    // =========================
    @PutMapping("/products/{productId}")
    public Object updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        for (Product product : products) {

            if (product.getProductId()
                    .equals(productId)) {

                product.setProductName(
                        updatedProduct.getProductName());

                product.setPrice(
                        updatedProduct.getPrice());

                return product;
            }
        }

        return "Product with ID "
                + productId
                + " not found";
    }

    // =========================
    // DELETE PRODUCT
    // =========================
    @DeleteMapping("/products/{productId}")
    public String deleteProduct(
            @PathVariable String productId) {

        for (Product product : products) {

            if (product.getProductId()
                    .equals(productId)) {

                products.remove(product);

                return "Deleted product with ID: "
                        + productId;
            }
        }

        return "Product with ID "
                + productId
                + " not found";
    }
}