package com.saasapp.business_management.controller;

import com.saasapp.business_management.dto.InventoryItemDTO;
import com.saasapp.business_management.service.InventoryAnalyticsService;
import com.saasapp.business_management.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;
    private final InventoryAnalyticsService analyticsService;

    public InventoryController(InventoryService service, InventoryAnalyticsService analyticsService) {
        this.service = service;
        this.analyticsService = analyticsService;
    }

    @GetMapping("/analytics/{businessId}/total-value")
    public ResponseEntity<Double> getTotalStockValue(@PathVariable Long businessId) {
        return ResponseEntity.ok(analyticsService.calculateTotalStockValue(businessId));
    }

    @GetMapping("/analytics/{businessId}/low-stock")
    public ResponseEntity<List<InventoryItemDTO>> getLowStockItems(@PathVariable Long businessId) {
        return ResponseEntity.ok(analyticsService.getLowStockItems(businessId));
    }

    @PostMapping
    public ResponseEntity<InventoryItemDTO> create( @Valid @RequestBody InventoryItemDTO dto) {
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
