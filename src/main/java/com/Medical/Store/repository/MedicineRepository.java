package com.Medical.Store.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Medical.Store.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    List<Medicine> findByNameContainingIgnoreCase(String name);
    List<Medicine> findByCompanyContainingIgnoreCase(String company);
}