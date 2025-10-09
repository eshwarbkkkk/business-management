package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.BusinessDTO;

import java.util.List;

public interface BusinessService {
    BusinessDTO createBusiness(BusinessDTO businessDTO);
    BusinessDTO getBusinessById(Long id);
    List<BusinessDTO> getAllBusinesses();
    BusinessDTO updateBusiness(Long id, BusinessDTO businessDTO);
    void deleteBusiness(Long id);
}
