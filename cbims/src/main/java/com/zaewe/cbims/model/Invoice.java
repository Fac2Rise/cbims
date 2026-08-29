package com.zaewe.cbims.model;

import com.zaewe.cbims.model.Company;
import com.zaewe.cbims.model.InvoiceItem;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "invoice_number", unique = true, nullable = false)
    private String invoiceNumber;
    private LocalDate invoiceDate;
    private BigDecimal totalAmount;
    private BigDecimal grsWeight;
    private BigDecimal totalNetWeight;
    private String truckNo;

    // Consigner and Consignee (from previous setup)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consigner_id", nullable = false)
    @JsonIgnoreProperties({"consignerInvoices", "consigneeInvoices"})
    private Company consigner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consignee_id", nullable = false)
    @JsonIgnoreProperties({"consignerInvoices", "consigneeInvoices"})
    private Company consignee;

    // One invoice has many invoice items
    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceItem> invoiceItems = new ArrayList<>();

    // Helper methods
    public void addInvoiceItem(InvoiceItem item) {
        invoiceItems.add(item);
        item.setInvoice(this);
    }

    public void removeInvoiceItem(InvoiceItem item) {
        invoiceItems.remove(item);
        item.setInvoice(null);
    }

    // Constructors
    public Invoice() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getGrsWeight() { return grsWeight; }
    public void setGrsWeight(BigDecimal grsWeight) { this.grsWeight = grsWeight; }

    public String getTruckNo() { return truckNo; }
    public void setTruckNo(String truckNo) { this.truckNo = truckNo; }

    public BigDecimal getTotalNetWeight() { return totalNetWeight; }
    public void setTotalNetWeight(BigDecimal totalNetWeight) { this.totalNetWeight = totalNetWeight; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public Company getConsigner() { return consigner; }
    public void setConsigner(Company consigner) { this.consigner = consigner; }

    public Company getConsignee() { return consignee; }
    public void setConsignee(Company consignee) { this.consignee = consignee; }

    public List<InvoiceItem> getInvoiceItems() { return invoiceItems; }
    public void setInvoiceItems(List<InvoiceItem> invoiceItems) {
        this.invoiceItems = invoiceItems;
    }
}