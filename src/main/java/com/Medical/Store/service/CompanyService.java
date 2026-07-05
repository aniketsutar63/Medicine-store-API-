package com.Medical.Store.service;

import java.util.List;
import com.Medical.Store.entity.Company;

public interface CompanyService {
    Company addCompany(Company company);
    List<Company> getAllCompanies();
    Company getCompanyById(Long id);
    List<Company> searchByName(String name);
}