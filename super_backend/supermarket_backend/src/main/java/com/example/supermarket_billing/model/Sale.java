package com.example.supermarket_billing.model;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Sale {
    private int id;
    private Date date;
    private String cashier;
    private List<SaleItem> items;
    private double subtotal;
    private double gst;
    private double total;

    public Sale() {
        this.date = new Date();
        this.items = new ArrayList<>();
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getCashier() { return cashier; }
    public void setCashier(String cashier) { this.cashier = cashier; }

    public List<SaleItem> getItems() { return items; }
    public void setItems(List<SaleItem> items) { this.items = items; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getGst() { return gst; }
    public void setGst(double gst) { this.gst = gst; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
