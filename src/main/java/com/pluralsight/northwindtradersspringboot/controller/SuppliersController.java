package com.pluralsight.northwindtradersspringboot.controller;


import com.pluralsight.northwindtradersspringboot.model.Suppliers;
import com.pluralsight.northwindtradersspringboot.service.SuppliersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SuppliersController {

    private final SuppliersService suppliersService;

    public SuppliersController(SuppliersService suppliersService){
        this.suppliersService = suppliersService;
    }

    @GetMapping
    public List<Suppliers> getAllSuppliers(){
        return suppliersService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public Suppliers getSuppliersById(@PathVariable Long id){
        return suppliersService.getSupplierById(id);
    }

    @PostMapping
    public ResponseEntity<Suppliers> createSupplier(@RequestBody Suppliers suppliers){
        return ResponseEntity.ok(suppliersService.createSupplier(suppliers));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Suppliers> updateSupplier(@PathVariable Long id , @RequestBody Suppliers suppliers){
        return ResponseEntity.ok(suppliersService.updateSupplier(id, suppliers));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id){
        suppliersService.deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }
}
