package com.example.supermarket_billing.services;

import com.example.supermarket_billing.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public ProductService() {
        // Initialize with some products
        products.add(new Product(idCounter.getAndIncrement(), "Milk", 50.0, "Dairy", 100));
        products.add(new Product(idCounter.getAndIncrement(), "Bread", 30.0, "Bakery", 50));
        products.add(new Product(idCounter.getAndIncrement(), "Rice", 80.0, "Grocery", 200));
        products.add(new Product(idCounter.getAndIncrement(), "Soap", 25.0, "Personal Care", 150));
        products.add(new Product(idCounter.getAndIncrement(), "Biscuits", 20.0, "Snacks", 300));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public Product getProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Product addProduct(Product product) {
        product.setId(idCounter.getAndIncrement());
        products.add(product);
        return product;
    }

    public Product updateProduct(int id, Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                updatedProduct.setId(id);
                products.set(i, updatedProduct);
                return updatedProduct;
            }
        }
        return null;
    }

    public boolean deleteProduct(int id) {
        return products.removeIf(p -> p.getId() == id);
    }

    public void updateStock(int productId, int quantity) {
        Product product = getProductById(productId);
        if (product != null) {
            product.setStock(product.getStock() - quantity);
        }
    }
}
