package com.saasapp.business_management.dto;

import java.time.LocalDateTime;

public class BusinessDTO {

    private Long id;
    private String name;
    private String type;
    private String address;
    private String email;
    private String phoneNumber;
    private LocalDateTime createdDate;

    public BusinessDTO() {}

    public BusinessDTO(Long id, String name, String type, String address,
                       String email, String phoneNumber, LocalDateTime createdDate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdDate = createdDate;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
