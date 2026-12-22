package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Suppliers;
import com.pluralsight.northwindtradersspringboot.repository.SuppliersRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuppliersService {

    private SuppliersRepository suppliersRepository;

    public SuppliersService(SuppliersRepository suppliersRepository) {
        this.suppliersRepository = suppliersRepository;
    }

    public List<Suppliers> getAllSuppliers(){
        return suppliersRepository.findAll();
    }

    public Suppliers getSupplierById(Long id){
        return suppliersRepository.findById(id).get();
    }

    public Suppliers createSupplier(Suppliers suppliers){
        return suppliersRepository.save(suppliers);
    }

    public Suppliers updateSupplier(Long id, Suppliers suppliers){

        Suppliers existingSupplier = suppliersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No suppliers found"));

        existingSupplier.setCompanyName(suppliers.getCompanyName());

        return suppliersRepository.save(existingSupplier);
    }

    public void deleteSupplier(Long id){
        suppliersRepository.deleteById(id);
    }
}





