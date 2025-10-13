package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.BusinessDTO;
import com.saasapp.business_management.entity.Business;
import com.saasapp.business_management.exception.BusinessNotFoundException;
import com.saasapp.business_management.repository.BusinessRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BusinessServiceTest {



    @Mock
    private BusinessRepository businessRepository;

    @InjectMocks
    private BusinessServiceImpl businessService;

    private Business business;
    private BusinessDTO businessDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        business = new Business();
        business.setId(1L);
        business.setName("Tech Hub");
        business.setType("IT");
        business.setAddress("Bangalore");
        business.setEmail("contact@techhub.com");
        business.setPhoneNumber("9876543210");
        business.setCreatedDate(LocalDateTime.now());

        businessDTO = new BusinessDTO();
        businessDTO.setId(1L);
        businessDTO.setName("Tech Hub");
        businessDTO.setType("IT");
        businessDTO.setAddress("Bangalore");
        businessDTO.setEmail("contact@techhub.com");
        businessDTO.setPhoneNumber("9876543210");
        businessDTO.setCreatedDate(LocalDateTime.now());
    }

    @Test
    void testCreateBusiness() {
        when(businessRepository.save(any(Business.class))).thenReturn(business);

        BusinessDTO saved = businessService.createBusiness(businessDTO);

        assertNotNull(saved);
        assertEquals("Tech Hub", saved.getName());
        verify(businessRepository, times(1)).save(any(Business.class));
    }

    @Test
    void testGetBusinessById() {
        when(businessRepository.findById(1L)).thenReturn(Optional.of(business));

        BusinessDTO found = businessService.getBusinessById(1L);

        assertEquals("Tech Hub", found.getName());
        verify(businessRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllBusinesses() {
        when(businessRepository.findAll()).thenReturn(Arrays.asList(business));

        List<BusinessDTO> businesses = businessService.getAllBusinesses();

        assertEquals(1, businesses.size());
        assertEquals("Tech Hub", businesses.get(0).getName());
    }

    @Test
    void testUpdateBusiness() {
        when(businessRepository.findById(1L)).thenReturn(Optional.of(business));
        when(businessRepository.save(any(Business.class))).thenReturn(business);

        BusinessDTO updated = businessService.updateBusiness(1L, businessDTO);

        assertNotNull(updated);
        assertEquals("Tech Hub", updated.getName());
        verify(businessRepository, times(1)).save(any(Business.class));
    }

    @Test
    void testDeleteBusiness() {
        when(businessRepository.existsById(1L)).thenReturn(true);

        businessService.deleteBusiness(1L);

        verify(businessRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetBusinessById_NotFound() {
        when(businessRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BusinessNotFoundException.class, () -> businessService.getBusinessById(1L));
    }


    @Test
    void testDeleteBusiness_NotFound() {
        when(businessRepository.existsById(99L)).thenReturn(false);

        assertThrows(BusinessNotFoundException.class, () -> businessService.deleteBusiness(99L));
    }
}
