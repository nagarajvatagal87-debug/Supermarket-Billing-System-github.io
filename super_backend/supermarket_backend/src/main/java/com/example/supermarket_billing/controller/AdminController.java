package com.example.supermarket_billing.controller;

import com.example.supermarket_billing.model.Product;
import com.example.supermarket_billing.model.Sale;
import com.example.supermarket_billing.services.BillingService;
import com.example.supermarket_billing.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private ProductService productService;

    @Autowired
    private BillingService billingService;

    // Product Management
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/products/{id}")
    public Map<String, Boolean> deleteProduct(@PathVariable int id) {
        boolean deleted = productService.deleteProduct(id);
        return Map.of("success", deleted);
    }

    // Sales Summary
    @GetMapping("/sales")
    public List<Sale> getAllSales() {
        return billingService.getAllSales();
    }

    @GetMapping("/sales/total")
    public Map<String, Double> getTotalSales() {
        return Map.of(
                "totalSales", billingService.getTotalSales(),
                "totalGST", billingService.getTotalGST()
        );
    }

    @GetMapping("/sales/date")
    public List<Sale> getSalesByDate(@RequestParam String dateStr) {
        // Simple date parsing (format: "yyyy-MM-dd")
        try {
            Date date = new Date(dateStr); // Simplified - in production use SimpleDateFormat
            return billingService.getSalesByDate(date);
        } catch (Exception e) {
            return List.of();
        }
    }
}
