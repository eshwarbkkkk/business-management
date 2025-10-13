package com.saasapp.business_management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Business name is required")
    private String itemName;
    private String skuCode;
    @Min(value = 0,message = "Quantity cannot be negative")
    private  int quantity;
    private  double pricePerUnit;
    private  int reorderLevel;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "business_id")
    private Business business;

    public InventoryItem() {
    }

    // (Optional) you can add a full-args constructor for testing convenience
    public InventoryItem(Long id, String itemName, String skuCode, int quantity,
                         double pricePerUnit, int reorderLevel, Business business) {
        this.id = id;
        this.itemName = itemName;
        this.skuCode = skuCode;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.reorderLevel = reorderLevel;
        this.business = business;
    }

}
