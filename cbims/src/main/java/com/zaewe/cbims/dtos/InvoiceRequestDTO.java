package com.zaewe.cbims.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class InvoiceRequestDTO {

    private String invoiceNumber;
    private LocalDate invoiceDate;
    private BigDecimal totalAmount;
    private String consignerCode;
    private String consigneeCode;
    private List<InvoiceItemRequestDTO> invoiceItems;

    // Getters and Setters
    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getConsignerCode() { return consignerCode; }
    public void setConsignerCode(String consignerCode) { this.consignerCode = consignerCode; }

    public String getConsigneeCode() { return consigneeCode; }
    public void setConsigneeCode(String consigneeCode) { this.consigneeCode = consigneeCode; }

    public List<InvoiceItemRequestDTO> getInvoiceItems() { return invoiceItems; }
    public void setInvoiceItems(List<InvoiceItemRequestDTO> invoiceItems) { this.invoiceItems = invoiceItems; }
}
