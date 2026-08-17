package com.zaewe.cbims.repo;

import com.zaewe.cbims.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepo extends JpaRepository <Company, Long> {
}
