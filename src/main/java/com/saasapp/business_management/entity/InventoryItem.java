package com.saasapp.business_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private String skuCode;
    private  int quantity;
    private  double pricePerUnit;
    private  int reorderLevel;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "business_id")
    private Business business;


}
