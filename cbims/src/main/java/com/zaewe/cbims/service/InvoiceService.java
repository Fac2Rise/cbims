package com.zaewe.cbims.service;

import com.zaewe.cbims.dtos.InvoiceRequestDTO;
import com.zaewe.cbims.dtos.InvoiceItemRequestDTO;
import com.zaewe.cbims.model.Company;
import com.zaewe.cbims.model.Invoice;
import com.zaewe.cbims.model.InvoiceItem;
import com.zaewe.cbims.model.Item;
import com.zaewe.cbims.repo.CompanyRepo;
import com.zaewe.cbims.repo.InvoiceRepo;
import com.zaewe.cbims.repo.ItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepo invoiceRepo;

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private ItemRepo itemRepo;

    @Transactional
    public Invoice createInvoice(InvoiceRequestDTO dto) {
        // 1. Create the new Invoice entity
        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber(dto.getInvoiceNumber());
        invoice.setInvoiceDate(dto.getInvoiceDate());
        invoice.setTotalAmount(dto.getTotalAmount());
        invoice.setGrsWeight(dto.getGrsWeight());
        invoice.setTruckNo(dto.getTruckNo());
        invoice.setTotalNetWeight(dto.getTotalNetWeight());

        // 2. Fetch and set the Consigner and Consignee
        // Note: Replace "findByCompanyCode" with the actual method name in your CompanyRepository
        Company consigner = companyRepo.findByCompanyCode(dto.getConsignerCode())
                .orElseThrow(() -> new RuntimeException("Consigner not found for code: " + dto.getConsignerCode()));

        Company consignee = companyRepo.findByCompanyCode(dto.getConsigneeCode())
                .orElseThrow(() -> new RuntimeException("Consignee not found for code: " + dto.getConsigneeCode()));

        invoice.setConsigner(consigner);
        invoice.setConsignee(consignee);

        // 3. Process and attach each InvoiceItem
        if (dto.getInvoiceItems() != null) {
            for (InvoiceItemRequestDTO itemDto : dto.getInvoiceItems()) {
                // Fetch the catalog item
                Item catalogItem = itemRepo.findByItemCode(itemDto.getItemCode())
                        .orElseThrow(() -> new RuntimeException("Item not found for code: " + itemDto.getItemCode()));

                // Create the new InvoiceItem
                InvoiceItem invoiceItem = new InvoiceItem();
                invoiceItem.setItem(catalogItem);
                invoiceItem.setQuantity(itemDto.getQuantity());
                invoiceItem.setPackaging(itemDto.getPackaging());
                invoiceItem.setNetWeight(itemDto.getNetWeight());
                invoiceItem.setUnitPrice(itemDto.getUnitPrice());

                // Calculate the total price based on your entity's helper method
                invoiceItem.calculateTotalPrice();

                // Add the item to the invoice using your helper method (this handles the bidirectional relationship)
                invoice.addInvoiceItem(invoiceItem);
            }
        }

        // 4. Save the Invoice. Because CascadeType.ALL is configured,
        // this will also save all the attached InvoiceItems automatically.
        return invoiceRepo.save(invoice);
    }

    public String generateNextInvoiceNumber() {
        Optional<Invoice> lastInvoice = invoiceRepo.findTopByOrderByIdDesc();

        if (lastInvoice.isPresent() && lastInvoice.get().getInvoiceNumber() != null) {
            String lastNumberStr = lastInvoice.get().getInvoiceNumber();

            try {
                String numericPart = lastNumberStr.replace("INV-", "");
                int nextNumber = Integer.parseInt(numericPart) + 1;

                // Format the number to always have 4 digits (e.g., 0001, 0042, 0105)
                return "INV-" + String.format("%04d", nextNumber);

            } catch (NumberFormatException e) {
                // Fallback if parsing fails
                return "INV-0001";
            }
        } else {
            // First invoice in the system
            return "INV-0001"; // Note: You might want this to be "INV-0001"
        }
    }
}
