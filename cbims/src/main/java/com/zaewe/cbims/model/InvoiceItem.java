package com.zaewe.cbims.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_item")
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;
    private BigDecimal netWeight;
    private BigDecimal unitPrice;   // Price at time of invoice (can differ from catalog)
    private BigDecimal totalPrice;  // quantity * unitPrice

    // Foreign Key to Invoice
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    @JsonIgnore
    private Invoice invoice;

    // Foreign Key to Item (Product Catalog)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    @JsonIgnoreProperties({"invoiceItems"})  // Prevent recursion
    private Item item;

    // Constructors
    public InvoiceItem() {}

    // Helper method to create from catalog item
    public static InvoiceItem fromItem(Item item, Integer quantity) {
        InvoiceItem invoiceItem = new InvoiceItem();
        invoiceItem.setItem(item);
        invoiceItem.setQuantity(quantity);
        invoiceItem.setUnitPrice(item.getUnitPrice());  // Get price from catalog
        invoiceItem.calculateTotalPrice();
        return invoiceItem;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
        calculateTotalPrice();
    }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        calculateTotalPrice();
    }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }

    public BigDecimal getNetWeight() { return netWeight; }
    public void setNetWeight(BigDecimal netWeight) { this.netWeight = netWeight; }

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }

    // Calculate total price
    public void calculateTotalPrice() {
        if (this.quantity != null && this.unitPrice != null) {
            this.totalPrice = this.netWeight.multiply(this.unitPrice);
        }
    }
}