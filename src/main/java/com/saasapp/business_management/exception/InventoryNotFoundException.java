package com.saasapp.business_management.exception;

public class InventoryNotFoundException extends RuntimeException{
    public InventoryNotFoundException(Long id){
        super("Inventory item not found with ID: "+id);
    }
}
