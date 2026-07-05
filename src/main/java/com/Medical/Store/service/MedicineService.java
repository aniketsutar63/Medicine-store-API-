package com.Medical.Store.service;

import java.util.List;

import com.Medical.Store.entity.Medicine;





public interface MedicineService {
    Medicine addMedicine(Medicine medicine);
    List<Medicine> getAllMedicines();
    Medicine getMedicineById(Long id);
    Medicine updateMedicine(Long id, Medicine medicine);
    void deleteMedicine(Long id);
    List<Medicine> searchByName(String name);
}