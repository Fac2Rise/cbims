package com.zaewe.cbims.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "company")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String companyCode;
    private String companyName;
    private String companyAddress;

    // One company can be consigner in many invoices
    @OneToMany(mappedBy = "consigner", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Invoice> consignerInvoices = new ArrayList<>();

    // One company can be consignee in many invoices
    @OneToMany(mappedBy = "consignee", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Invoice> consigneeInvoices = new ArrayList<>();

    public Company () {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String cName) {
        this.companyName = cName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String cAddress) {
        this.companyAddress = cAddress;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String cCode) {
        this.companyCode = cCode;
    }

    public List<Invoice> getconsignerInvoices() {
        return consignerInvoices;
    }

    public void setconsignerInvoices(List<Invoice> consignerInvoices) {
        this.consignerInvoices = consignerInvoices;
    }

    public List<Invoice> getConsigneeInvoices() {
        return consigneeInvoices;
    }

    public void setConsigneeInvoices(List<Invoice> consigneeInvoices) {
        this.consigneeInvoices = consigneeInvoices;
    }
}
