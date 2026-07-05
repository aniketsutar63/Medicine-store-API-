package com.Medical.Store.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Medical.Store.entity.Medicine;
import com.Medical.Store.exception.ResourceNotFoundException;
import com.Medical.Store.repository.MedicineRepository;



@Service
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private MedicineRepository repository;

    @Override
    public Medicine addMedicine(Medicine medicine) {
        return repository.save(medicine);
    }

    @Override
    public List<Medicine> getAllMedicines() {
        return repository.findAll();
    }

    @Override
    public Medicine getMedicineById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id: " + id));
    }

    @Override
    public Medicine updateMedicine(Long id, Medicine medicineDetails) {
        Medicine medicine = getMedicineById(id);
        medicine.setName(medicineDetails.getName());
        medicine.setBatchNumber(medicineDetails.getBatchNumber());
        medicine.setPrice(medicineDetails.getPrice());
        medicine.setQuantity(medicineDetails.getQuantity());
        medicine.setExpiryDate(medicineDetails.getExpiryDate());
        medicine.setCategory(medicineDetails.getCategory());
        medicine.setCompany(medicineDetails.getCompany());
        return repository.save(medicine);
    }

    @Override
    public void deleteMedicine(Long id) {
        Medicine medicine = getMedicineById(id);
        repository.delete(medicine);
    }

    @Override
    public List<Medicine> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}