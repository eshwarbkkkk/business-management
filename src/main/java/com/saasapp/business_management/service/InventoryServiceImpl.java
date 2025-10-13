package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.InventoryItemDTO;
import com.saasapp.business_management.entity.Business;
import com.saasapp.business_management.entity.InventoryItem;
import com.saasapp.business_management.repository.BusinessRepository;
import com.saasapp.business_management.repository.InventoryItemRepository;
import com.saasapp.business_management.service.InventoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InventoryServiceImpl implements InventoryService {



    private final InventoryItemRepository repo;
    private final BusinessRepository businessRepo;

    public InventoryServiceImpl(InventoryItemRepository repo, BusinessRepository businessRepo) {
        this.repo = repo;
        this.businessRepo = businessRepo;
    }

    private InventoryItemDTO mapToDTO(InventoryItem item) {
        return InventoryItemDTO.builder()
                .id(item.getId())
                .itemName(item.getItemName())
                .skuCode(item.getSkuCode())
                .quantity(item.getQuantity())
                .pricePerUnit(item.getPricePerUnit())
                .reorderLevel(item.getReorderLevel())
                .businessId(item.getBusiness().getId())
                .build();
    }

    private InventoryItem mapToEntity(InventoryItemDTO dto, Business business) {
        InventoryItem item = new InventoryItem();
        item.setItemName(dto.getItemName());
        item.setSkuCode(dto.getSkuCode());
        item.setQuantity(dto.getQuantity());
        item.setPricePerUnit(dto.getPricePerUnit());
        item.setReorderLevel(dto.getReorderLevel());
        item.setBusiness(business);
        return item;
    }

    @Override
    public InventoryItemDTO createInventoryItem(InventoryItemDTO dto) {
        Business business = businessRepo.findById(dto.getBusinessId())
                .orElseThrow(() -> new RuntimeException("Business not found"));
        InventoryItem item = mapToEntity(dto, business);
        return mapToDTO(repo.save(item));
    }

    @Override
    public InventoryItemDTO getInventoryItemById(Long id) {
        InventoryItem item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        return mapToDTO(item);
    }

    @Override
    public List<InventoryItemDTO> getAllInventoryItemsByBusiness(Long businessId) {
        return repo.findByBusinessId(businessId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public InventoryItemDTO updateInventoryItem(Long id, InventoryItemDTO dto) {
        InventoryItem item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        item.setItemName(dto.getItemName());
        item.setQuantity(dto.getQuantity());
        item.setPricePerUnit(dto.getPricePerUnit());
        item.setReorderLevel(dto.getReorderLevel());
        return mapToDTO(repo.save(item));
    }

    @Override
    public void deleteInventoryItem(Long id) {
        repo.deleteById(id);
    }
}
