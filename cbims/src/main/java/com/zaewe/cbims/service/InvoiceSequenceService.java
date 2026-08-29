package com.zaewe.cbims.service;

import com.zaewe.cbims.model.InvoiceSequence;
import com.zaewe.cbims.repo.InvoiceSequenceRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InvoiceSequenceService {

    private static final String INVOICE_KEY = "INVOICE_SEQ";

    @Autowired
    private InvoiceSequenceRepo sequenceRepo;

    @Transactional
    public String getNextInvoiceNumber() {
        // 1. Fetch the row with a row-level DB write lock
        InvoiceSequence sequence = sequenceRepo.findBySequenceKeyWithLock(INVOICE_KEY)
                .orElseGet(() -> sequenceRepo.save(new InvoiceSequence(INVOICE_KEY, 0L)));

        // 2. Increment the counter
        long nextVal = sequence.getCurrentValue() + 1;
        sequence.setCurrentValue(nextVal);
        sequenceRepo.save(sequence);

        // 3. Return formatted string, e.g., INV-0001
        return String.format("INV-%04d", nextVal);
    }
}
