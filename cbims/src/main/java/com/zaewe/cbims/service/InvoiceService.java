package com.zaewe.cbims.service;

import com.zaewe.cbims.dtos.InvoiceRequestDTO;
import com.zaewe.cbims.dtos.InvoiceItemRequestDTO;
import com.zaewe.cbims.exception.InvoiceNotFoundException;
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

import java.util.List;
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
        Invoice invoice = new Invoice();

        String invoiceNo = generateNextInvoiceNumber();

        invoice.setInvoiceNumber(invoiceNo);
        populateInvoiceFields(invoice, dto);
        return invoiceRepo.save(invoice);
    }

    // 核心新增：Update 发票业务逻辑
    @Transactional
    public Invoice updateInvoice(Long id, InvoiceRequestDTO dto) {
        Invoice invoice = invoiceRepo.findById(id)
                .orElseThrow(() -> new InvoiceNotFoundException(id));

        // 1. 清除原有的明细项（配合 orphanRemoval = true 会自动删除旧记录）
        if (invoice.getInvoiceItems() != null) {
            invoice.getInvoiceItems().clear();
        }

        // 2. 重新填充表头及明细数据
        invoice.setInvoiceNumber(dto.getInvoiceNumber());
        populateInvoiceFields(invoice, dto);

        return invoiceRepo.save(invoice);
    }

    private void populateInvoiceFields(Invoice invoice, InvoiceRequestDTO dto) {

        invoice.setInvoiceDate(dto.getInvoiceDate());
        invoice.setTotalAmount(dto.getTotalAmount());
        invoice.setGrsWeight(dto.getGrsWeight());
        invoice.setTruckNo(dto.getTruckNo());
        invoice.setTotalNetWeight(dto.getTotalNetWeight());

        // 查找 Consigner 和 Consignee
        Company consigner = companyRepo.findByCompanyCode(dto.getConsignerCode())
                .orElseThrow(() -> new RuntimeException("Consigner not found for code: " + dto.getConsignerCode()));

        Company consignee = companyRepo.findByCompanyCode(dto.getConsigneeCode())
                .orElseThrow(() -> new RuntimeException("Consignee not found for code: " + dto.getConsigneeCode()));

        invoice.setConsigner(consigner);
        invoice.setConsignee(consignee);

        // 组装并挂载商品明细
        if (dto.getInvoiceItems() != null) {
            for (InvoiceItemRequestDTO itemDto : dto.getInvoiceItems()) {
                Item catalogItem = itemRepo.findByItemCode(itemDto.getItemCode())
                        .orElseThrow(() -> new RuntimeException("Item not found for code: " + itemDto.getItemCode()));

                InvoiceItem invoiceItem = new InvoiceItem();
                invoiceItem.setItem(catalogItem);
                invoiceItem.setQuantity(itemDto.getQuantity());
                invoiceItem.setPackaging(itemDto.getPackaging() != null ? itemDto.getPackaging() : catalogItem.getPackageType());
                invoiceItem.setNetWeight(itemDto.getNetWeight());
                invoiceItem.setUnitPrice(itemDto.getUnitPrice());

                // 计算总价
                invoiceItem.calculateTotalPrice();

                // 建立双向关联[cite: 1, 2]
                invoice.addInvoiceItem(invoiceItem);
            }
        }
    }

    public String generateNextInvoiceNumber() {
        List<String> existingNumbers = invoiceRepo.findAllInvoiceNumbers();

        int maxNumber = 0;
        for (String invNo : existingNumbers) {
            if (invNo != null && invNo.startsWith("INV-")) {
                try {
                    int num = Integer.parseInt(invNo.replace("INV-", "").trim());
                    if (num > maxNumber) {
                        maxNumber = num;
                    }
                } catch (NumberFormatException ignored) {}
            }
        }

        int nextNumber = maxNumber + 1;
        return "INV-" + String.format("%05d", nextNumber);
    }
}