package com.saasapp.business_management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saasapp.business_management.dto.InventoryItemDTO;
import com.saasapp.business_management.service.InventoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InventoryController.class)
@AutoConfigureMockMvc(addFilters = false) // ✅ disable Spring Security filters
public class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InventoryService inventoryService;

    @Autowired
    private ObjectMapper objectMapper;

    private InventoryItemDTO sampleItem;

    @BeforeEach
    void setUp() {
        sampleItem = new InventoryItemDTO();
        sampleItem.setId(1L);
        sampleItem.setItemName("Laptop");
        sampleItem.setSkuCode("SKU123");
        sampleItem.setQuantity(10);
        sampleItem.setPricePerUnit(55000.0);
        sampleItem.setReorderLevel(3);
        sampleItem.setBusinessId(1001L);
    }

    @Test
    void testCreateInventoryItem() throws Exception {
        Mockito.when(inventoryService.createInventoryItem(any(InventoryItemDTO.class)))
                .thenReturn(sampleItem);

        mockMvc.perform(post("/api/inventory")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleItem)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.itemName").value("Laptop"))
                .andExpect(jsonPath("$.skuCode").value("SKU123"));
    }

    @Test
    void testGetInventoryItemById() throws Exception {
        Mockito.when(inventoryService.getInventoryItemById(1L))
                .thenReturn(sampleItem);

        mockMvc.perform(get("/api/inventory/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.itemName").value("Laptop"));
    }

    @Test
    void testGetAllInventoryItemsByBusiness() throws Exception {
        Mockito.when(inventoryService.getAllInventoryItemsByBusiness(1001L))
                .thenReturn(List.of(sampleItem));

        mockMvc.perform(get("/api/inventory/business/1001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].itemName").value("Laptop"))
                .andExpect(jsonPath("$[0].skuCode").value("SKU123"));
    }

    @Test
    void testUpdateInventoryItem() throws Exception {
        InventoryItemDTO updatedItem = new InventoryItemDTO();
        updatedItem.setId(1L);
        updatedItem.setItemName("Monitor");
        updatedItem.setSkuCode("SKU999");
        updatedItem.setQuantity(5);
        updatedItem.setPricePerUnit(12000.0);
        updatedItem.setReorderLevel(2);
        updatedItem.setBusinessId(1001L);

        Mockito.when(inventoryService.updateInventoryItem(eq(1L), any(InventoryItemDTO.class)))
                .thenReturn(updatedItem);

        mockMvc.perform(put("/api/inventory/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedItem)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itemName").value("Monitor"))
                .andExpect(jsonPath("$.skuCode").value("SKU999"));
    }

    @Test
    void testDeleteInventoryItem() throws Exception {
        mockMvc.perform(delete("/api/inventory/1"))
                .andExpect(status().isNoContent());

        Mockito.verify(inventoryService).deleteInventoryItem(1L);
    }
}


