package com.zaewe.cbims.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "invoice_item")
public class InvoiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;
    private String packaging;       // "TONG" or "KOTAK"
    private BigDecimal netWeight;
    private BigDecimal unitPrice;   // Price recorded at time of invoice
    private BigDecimal totalPrice;  // Total calculated price

    // Foreign Key to Invoice
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    @JsonIgnore
    private Invoice invoice;

    // Foreign Key to Item Catalog
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    @JsonIgnoreProperties({"invoiceItems"})
    private Item item;

    // Constructors
    public InvoiceItem() {}

    // Factory helper method
    public static InvoiceItem fromItem(Item item, Integer quantity, String packaging) {
        InvoiceItem invoiceItem = new InvoiceItem();
        invoiceItem.setItem(item);
        invoiceItem.setQuantity(quantity);
        invoiceItem.setPackaging(packaging != null ? packaging : (item != null ? item.getPackageType() : "TONG"));

        if (item != null) {
            invoiceItem.setUnitPrice(item.getUnitPrice());
            if (item.getUnitWeight() != null && quantity != null) {
                invoiceItem.setNetWeight(item.getUnitWeight().multiply(BigDecimal.valueOf(quantity)));
            }
        }
        invoiceItem.calculateTotalPrice();
        return invoiceItem;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
        if (this.item != null && this.item.getUnitWeight() != null && quantity != null) {
            this.netWeight = this.item.getUnitWeight().multiply(BigDecimal.valueOf(quantity));
        }
        calculateTotalPrice();
    }

    public String getPackaging() { return packaging; }
    public void setPackaging(String packaging) { this.packaging = packaging; }

    public BigDecimal getNetWeight() { return netWeight; }
    public void setNetWeight(BigDecimal netWeight) {
        this.netWeight = netWeight;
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

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }

    // Calculate total price: Unit Price * Quantity
    public void calculateTotalPrice() {
        if (this.quantity != null && this.unitPrice != null) {
            this.totalPrice = this.unitPrice.multiply(BigDecimal.valueOf(this.quantity));
        }
    }
}