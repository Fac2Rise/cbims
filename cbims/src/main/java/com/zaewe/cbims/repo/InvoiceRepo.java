package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepo extends JpaRepository <Invoice, Long > {
}
