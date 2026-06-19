package com.example.supermarket_billing.services;

import com.example.supermarket_billing.model.Sale;
import com.example.supermarket_billing.model.SaleItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class BillingService {

    @Autowired
    private ProductService productService;

    private List<Sale> sales = new ArrayList<>();
    private AtomicInteger saleIdCounter = new AtomicInteger(1);
    private final double GST_RATE = 0.18; // 18% GST

    public Sale createBill(List<SaleItem> items, String cashierName) {
        // Create new sale
        Sale sale = new Sale();
        sale.setId(saleIdCounter.getAndIncrement());
        sale.setCashier(cashierName);
        sale.setDate(new Date());

        // Calculate totals
        double subtotal = 0;
        List<SaleItem> validatedItems = new ArrayList<>();

        for (SaleItem item : items) {
            // Get product details
            var product = productService.getProductById(item.getProductId());
            if (product != null && product.getStock() >= item.getQuantity()) {
                SaleItem saleItem = new SaleItem(
                        product.getId(),
                        product.getName(),
                        item.getQuantity(),
                        product.getPrice()
                );
                validatedItems.add(saleItem);
                subtotal += saleItem.getTotal();

                // Update stock
                productService.updateStock(product.getId(), item.getQuantity());
            }
        }

        sale.setItems(validatedItems);
        sale.setSubtotal(subtotal);
        sale.setGst(subtotal * GST_RATE);
        sale.setTotal(subtotal + (subtotal * GST_RATE));

        // Save sale
        sales.add(sale);

        return sale;
    }

    public List<Sale> getAllSales() {
        return new ArrayList<>(sales);
    }

    public List<Sale> getSalesByDate(Date date) {
        List<Sale> result = new ArrayList<>();
        for (Sale sale : sales) {
            if (sale.getDate().getDate() == date.getDate() &&
                    sale.getDate().getMonth() == date.getMonth() &&
                    sale.getDate().getYear() == date.getYear()) {
                result.add(sale);
            }
        }
        return result;
    }

    public double getTotalSales() {
        return sales.stream().mapToDouble(Sale::getTotal).sum();
    }

    public double getTotalGST() {
        return sales.stream().mapToDouble(Sale::getGst).sum();
    }
}
