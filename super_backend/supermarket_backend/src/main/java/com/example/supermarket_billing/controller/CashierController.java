package com.example.supermarket_billing.controller;

import com.example.supermarket_billing.model.Product;
import com.example.supermarket_billing.model.Sale;
import com.example.supermarket_billing.model.SaleItem;
import com.example.supermarket_billing.services.BillingService;
import com.example.supermarket_billing.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cashier")
@CrossOrigin(origins = "*")
public class CashierController {

    @Autowired
    private ProductService productService;

    @Autowired
    private BillingService billingService;

    @GetMapping("/products")
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/bill")
    public Sale createBill(@RequestBody BillRequest request) {
        return billingService.createBill(request.getItems(), request.getCashierName());
    }

    // Inner class for bill request
    static class BillRequest {
        private List<SaleItem> items;
        private String cashierName;

        // Getters and Setters
        public List<SaleItem> getItems() { return items; }
        public void setItems(List<SaleItem> items) { this.items = items; }

        public String getCashierName() { return cashierName; }
        public void setCashierName(String cashierName) { this.cashierName = cashierName; }
    }
}
