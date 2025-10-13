package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.InventoryItemDTO;
import com.saasapp.business_management.entity.InventoryItem;
import com.saasapp.business_management.repository.InventoryItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryAnalyticsService {

//    private static final Logger logger = LoggerFactory.getLogger(BusinessService.class);

    private final InventoryItemRepository repository;

    public InventoryAnalyticsService(InventoryItemRepository repository){
        this.repository = repository;
    }

    public double calculateTotalStockValue(Long businessId){
        List<InventoryItem> items = repository.findByBusinessId(businessId);
        return items.stream()
                .mapToDouble(i -> i.getPricePerUnit()*i.getQuantity())
                .sum();
    }
    public List<InventoryItemDTO> getLowStockItems(Long businessId){
        List<InventoryItem> items = repository.findByBusinessId(businessId);
        return items.stream()
                .filter(i -> i.getQuantity() <= i.getReorderLevel())
                .map(i -> new InventoryItemDTO(
                        i.getId(),
                        i.getItemName(),
                        i.getSkuCode(),
                        i.getQuantity(),
                        i.getPricePerUnit(),
                        i.getReorderLevel(),
                        i.getBusiness().getId()
                )).collect(Collectors.toList());
    }


}
