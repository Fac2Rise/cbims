package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepo extends JpaRepository <Invoice, Long > {

    Optional<Invoice> findTopByOrderByIdDesc();

    @Query("SELECT i.invoiceNumber FROM Invoice i WHERE i.invoiceNumber LIKE 'INV-%'")
    List<String> findAllInvoiceNumbers();
}
