package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.InventoryItemDTO;
import com.saasapp.business_management.entity.Business;
import com.saasapp.business_management.entity.InventoryItem;
import com.saasapp.business_management.repository.BusinessRepository;
import com.saasapp.business_management.repository.InventoryItemRepository;
import com.saasapp.business_management.service.InventoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.mockito.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    @Mock
    private InventoryItemRepository inventoryItemRepository;

    @Mock
    private BusinessRepository businessRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private Business business;
    private InventoryItem item;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        business = new Business();
        business.setId(1L);
        business.setName("Eshwar Electronics");

        item = new InventoryItem();
        item.setId(10L);
        item.setItemName("Laptop");
        item.setSkuCode("SKU001");
        item.setQuantity(5);
        item.setPricePerUnit(55000);
        item.setReorderLevel(2);
        item.setBusiness(business);
    }

    @Test
    void testCreateInventoryItem_Success() {
        InventoryItemDTO dto = new InventoryItemDTO();
        dto.setItemName("Laptop");
        dto.setSkuCode("SKU001");
        dto.setQuantity(5);
        dto.setPricePerUnit(55000);
        dto.setReorderLevel(2);
        dto.setBusinessId(1L);

        when(businessRepository.findById(1L)).thenReturn(Optional.of(business));
        when(inventoryItemRepository.save(any(InventoryItem.class))).thenReturn(item);

        InventoryItemDTO created = inventoryService.createInventoryItem(dto);

        assertNotNull(created);
        assertEquals("Laptop", created.getItemName());
        assertEquals(1L, created.getBusinessId());
    }

    @Test
    void testGetInventoryItemById_Success() {
        when(inventoryItemRepository.findById(10L)).thenReturn(Optional.of(item));

        InventoryItemDTO dto = inventoryService.getInventoryItemById(10L);

        assertEquals("Laptop", dto.getItemName());
        assertEquals("SKU001", dto.getSkuCode());
    }

    @Test
    void testGetAllInventoryItemsByBusiness() {
        when(inventoryItemRepository.findByBusinessId(1L))
                .thenReturn(Collections.singletonList(item));

        List<InventoryItemDTO> list = inventoryService.getAllInventoryItemsByBusiness(1L);

        assertEquals(1, list.size());
        assertEquals("Laptop", list.get(0).getItemName());
    }

    @Test
    void testUpdateInventoryItem() {
        when(inventoryItemRepository.findById(10L)).thenReturn(Optional.of(item));
        when(inventoryItemRepository.save(any(InventoryItem.class))).thenReturn(item);

        InventoryItemDTO dto = new InventoryItemDTO();
        dto.setItemName("Updated Laptop");
        dto.setSkuCode("SKU001");
        dto.setQuantity(10);
        dto.setPricePerUnit(60000);
        dto.setReorderLevel(3);

        InventoryItemDTO updated = inventoryService.updateInventoryItem(10L, dto);

        assertEquals("Updated Laptop", updated.getItemName());
        assertEquals(10, updated.getQuantity());
    }

    @Test
    void testDeleteInventoryItem() {
        inventoryService.deleteInventoryItem(10L);
        verify(inventoryItemRepository, times(1)).deleteById(10L);
    }
}

