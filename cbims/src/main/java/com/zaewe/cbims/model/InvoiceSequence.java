package com.zaewe.cbims.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "invoice_sequence")
public class InvoiceSequence {

    @Id
    private String sequenceKey; // e.g., "INVOICE_SEQ"

    @Column(nullable = false)
    private Long currentValue;

    public InvoiceSequence() {}

    public InvoiceSequence(String sequenceKey, Long currentValue) {
        this.sequenceKey = sequenceKey;
        this.currentValue = currentValue;
    }

    public String getSequenceKey() { return sequenceKey; }
    public void setSequenceKey(String sequenceKey) { this.sequenceKey = sequenceKey; }

    public Long getCurrentValue() { return currentValue; }
    public void setCurrentValue(Long currentValue) { this.currentValue = currentValue; }
}
