package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InvoiceRepo extends JpaRepository <Invoice, Long > {

    Optional<Invoice> findTopByOrderByIdDesc();
}
