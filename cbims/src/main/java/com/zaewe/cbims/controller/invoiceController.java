package com.zaewe.cbims.controller;

import com.zaewe.cbims.exception.InvoiceNotFoundException;
import com.zaewe.cbims.exception.ItemNotFoundException;
import com.zaewe.cbims.model.Invoice;
import com.zaewe.cbims.model.Item;
import com.zaewe.cbims.repo.InvoiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
public class invoiceController {

    @Autowired
    public InvoiceRepo invoiceRepo;

    @PostMapping("/invoice")
    Invoice newInvoice (@RequestBody Invoice newInvoice) {
        return invoiceRepo.save(newInvoice);
    }

    // Get Item List
    @GetMapping("/invoices")
    List<Invoice> getAllInvoices() {
        return invoiceRepo.findAll();
    }

    // Get Item By ID
    @GetMapping("/invoice/{id}")
    Invoice getInvoiceByID(@PathVariable Long id) {
        return invoiceRepo.findById(id)
                .orElseThrow(()-> new InvoiceNotFoundException(id));
    }

    // Update Item Information
    @PutMapping("/invoice/{id}")
    Invoice updateInvoice (@RequestBody Invoice newInvoice, @PathVariable Long id) {
        return invoiceRepo.findById(id)
                .map(invoice -> {
                    invoice.setInvoiceNumber(newInvoice.getInvoiceNumber());
                    invoice.setInvoiceDate(newInvoice.getInvoiceDate());

                    return invoiceRepo.save(invoice);
                }).orElseThrow(()-> new InvoiceNotFoundException(id));
    }

    // Delete Item by ID
    @DeleteMapping("/invoice/{id}")
    String deleteItem(@PathVariable Long id) {
        if(!invoiceRepo.existsById(id)) {
            throw new ItemNotFoundException(id);
        }
        invoiceRepo.deleteById(id);
        return "Invoice with Id: " + id + " has been deleted successfully";
    }
}
