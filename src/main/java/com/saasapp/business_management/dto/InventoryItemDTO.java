package com.saasapp.business_management.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class InventoryItemDTO {
    private Long id;
    @NotBlank(message = "Business name is required")
    private  String itemName;
    private String skuCode;
    @Min(value = 0, message = "Quantity cannot be negative")
    private int quantity;
    private double pricePerUnit;
    private int reorderLevel;
    private Long businessId;

}
