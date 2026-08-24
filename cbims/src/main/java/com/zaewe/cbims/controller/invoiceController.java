package com.zaewe.cbims.controller;

import com.zaewe.cbims.dtos.InvoiceRequestDTO;
import com.zaewe.cbims.exception.InvoiceNotFoundException;
import com.zaewe.cbims.exception.ItemNotFoundException;
import com.zaewe.cbims.model.Invoice;
import com.zaewe.cbims.repo.InvoiceRepo;
import com.zaewe.cbims.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5173")
public class invoiceController {

    @Autowired
    public InvoiceRepo invoiceRepo;

    @Autowired
    public InvoiceService invoiceService;

    @PostMapping("/invoice")
    public ResponseEntity<Invoice> newInvoice(@RequestBody InvoiceRequestDTO request) {
        try {
            Invoice savedInvoice = invoiceService.createInvoice(request);
            // Use the builder pattern for success
            return ResponseEntity.status(HttpStatus.CREATED).body(savedInvoice);
        } catch (Exception e) {
            e.printStackTrace();
            // Use the builder pattern to return a 400 Bad Request with an empty body
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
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

    @GetMapping("/invoice/next-number")
    public ResponseEntity<String> getNextInvoiceNumber() {
        try {
            String nextNumber = invoiceService.generateNextInvoiceNumber();
            return ResponseEntity.ok(nextNumber);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Update Item Information
    @PutMapping("/invoice/{id}")
    Invoice updateInvoice (@RequestBody Invoice newInvoice, @PathVariable Long id) {
        return invoiceRepo.findById(id)
                .map(invoice -> {
                    invoice.setInvoiceNumber(newInvoice.getInvoiceNumber());
                    invoice.setInvoiceDate(newInvoice.getInvoiceDate());
                    invoice.setConsigner(newInvoice.getConsigner());
                    invoice.setConsignee(newInvoice.getConsignee());
                    invoice.setTotalAmount(newInvoice.getTotalAmount());
                    invoice.setInvoiceItems(newInvoice.getInvoiceItems());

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
