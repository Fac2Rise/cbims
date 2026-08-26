package com.zaewe.cbims.controller;

import com.zaewe.cbims.exception.CompanyNotFoundException;
import com.zaewe.cbims.exception.ItemNotFoundException;
import com.zaewe.cbims.model.Company;
import com.zaewe.cbims.repo.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:5173", "https://zaewe-cbims.vercel.app"})
public class companyController {

    @Autowired
    private CompanyRepo companyRepo;

    @PostMapping("/company")
    Company newCompany (@RequestBody Company newCompany) {
        return companyRepo.save(newCompany);
    }

    // Get Item List
    @GetMapping("/companies")
    List<Company> getAllCompany() {
        return companyRepo.findAll();
    }

    // Get Item By ID
    @GetMapping("/company/{id}")
    Company getCompanyById(@PathVariable Long id) {
        return companyRepo.findById(id)
                .orElseThrow(()-> new CompanyNotFoundException(id));
    }

    // Update Item Information
    @PutMapping("/company/{id}")
    Company updateCompany(@RequestBody Company newCompany, @PathVariable Long id) {
        return companyRepo.findById(id)
                .map(Company -> {
                    Company.setCompanyCode(newCompany.getCompanyCode());
                    Company.setCompanyName(newCompany.getCompanyName());
                    Company.setCompanyAddress(newCompany.getCompanyAddress());

                    return companyRepo.save(Company);
                }).orElseThrow(()-> new ItemNotFoundException(id));
    }

    // Delete Item by ID
    @DeleteMapping("/company/{id}")
    String deleteCompany(@PathVariable Long id) {
        if(!companyRepo.existsById(id)) {
            throw new ItemNotFoundException(id);
        }
        companyRepo.deleteById(id);
        return "Company with Id: " + id + " has been deleted successfully";
    }
}
