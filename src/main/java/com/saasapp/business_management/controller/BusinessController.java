package com.saasapp.business_management.controller;

import com.saasapp.business_management.dto.BusinessDTO;
import com.saasapp.business_management.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/businesses")
public class BusinessController {


    private final BusinessService businessService;
    @Autowired
    public BusinessController(BusinessService businessService) {
        this.businessService = businessService;
    }


    // ✅ Create Business
    @PostMapping
    public ResponseEntity<BusinessDTO> createBusiness(@RequestBody BusinessDTO businessDTO) {
        BusinessDTO created = businessService.createBusiness(businessDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // ✅ Get Business by Id
    @GetMapping("/{id}")
    public ResponseEntity<BusinessDTO> getBusinessById(@PathVariable Long id) {
        BusinessDTO business = businessService.getBusinessById(id);
        return ResponseEntity.ok(business);
    }

    // ✅ Get All Businesses
    @GetMapping
    public ResponseEntity<List<BusinessDTO>> getAllBusinesses() {
        List<BusinessDTO> businesses = businessService.getAllBusinesses();
        return ResponseEntity.ok(businesses);
    }

    // ✅ Update Business
    @PutMapping("/{id}")
    public ResponseEntity<BusinessDTO> updateBusiness(@PathVariable Long id, @RequestBody BusinessDTO businessDTO) {
        BusinessDTO updated = businessService.updateBusiness(id, businessDTO);
        return ResponseEntity.ok(updated);
    }

    // ✅ Delete Business
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBusiness(@PathVariable Long id) {
        businessService.deleteBusiness(id);
        return ResponseEntity.noContent().build();
    }
}
