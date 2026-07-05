package com.Medical.Store.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Medical.Store.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    List<Company> findByNameContainingIgnoreCase(String name);
}