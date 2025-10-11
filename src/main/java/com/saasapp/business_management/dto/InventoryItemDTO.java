package com.saasapp.business_management.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class InventoryItemDTO {
    private Long id;
    private  String itemName;
    private String skuCode;
    private int quantity;
    private double pricePerUnit;
    private int reorderLevel;
    private Long businessId;

}
