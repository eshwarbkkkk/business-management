package com.saasapp.business_management.controller;

import com.saasapp.business_management.dto.InventoryItemDTO;
import com.saasapp.business_management.service.InventoryService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<InventoryItemDTO> create(@RequestBody InventoryItemDTO dto) {
        return new ResponseEntity<>(service.createInventoryItem(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryItemDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getInventoryItemById(id));
    }

    @GetMapping("/business/{businessId}")
    public ResponseEntity<List<InventoryItemDTO>> getByBusiness(@PathVariable Long businessId) {
        return ResponseEntity.ok(service.getAllInventoryItemsByBusiness(businessId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryItemDTO> update(@PathVariable Long id, @RequestBody InventoryItemDTO dto) {
        return ResponseEntity.ok(service.updateInventoryItem(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteInventoryItem(id);
        return ResponseEntity.noContent().build();
    }
}
