package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.InventoryItemDTO;

import java.util.List;

public interface InventoryService {

    InventoryItemDTO createInventoryItem(InventoryItemDTO dto);
    InventoryItemDTO getInventoryItemById(Long id);
    List<InventoryItemDTO> getAllInventoryItemsByBusiness(Long businessId);
    InventoryItemDTO updateInventoryItem(Long id, InventoryItemDTO dto);
    void deleteInventoryItem(Long id);
}
