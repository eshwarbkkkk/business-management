package com.saasapp.business_management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saasapp.business_management.config.TestSecurityConfig;
import com.saasapp.business_management.dto.BusinessDTO;
import com.saasapp.business_management.service.BusinessService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BusinessController.class)
@Import(TestSecurityConfig.class) // ✅ disables security for tests
public class BusinessControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BusinessService businessService;

    @Autowired
    private ObjectMapper objectMapper;

    private BusinessDTO sampleBusiness;

    @BeforeEach
    void setup() {
        sampleBusiness = new BusinessDTO();
        sampleBusiness.setId(1L);
        sampleBusiness.setName("Test Business");
        sampleBusiness.setType("IT");
        sampleBusiness.setEmail("test@business.com");
    }

    // ✅ Test Create Business
    @Test
    void testCreateBusiness() throws Exception {
        Mockito.when(businessService.createBusiness(any(BusinessDTO.class)))
                .thenReturn(sampleBusiness);

        mockMvc.perform(post("/api/businesses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleBusiness)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Business"))
                .andExpect(jsonPath("$.type").value("IT"));
    }

    // ✅ Test Get Business by ID
    @Test
    void testGetBusinessById() throws Exception {
        Mockito.when(businessService.getBusinessById(1L))
                .thenReturn(sampleBusiness);

        mockMvc.perform(get("/api/businesses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Business"));
    }

    // ✅ Test Get All Businesses
    @Test
    void testGetAllBusinesses() throws Exception {
        BusinessDTO business2 = new BusinessDTO();
        business2.setId(2L);
        business2.setName("Second Business");
        business2.setType("Retail");

        List<BusinessDTO> businessList = Arrays.asList(sampleBusiness, business2);

        Mockito.when(businessService.getAllBusinesses()).thenReturn(businessList);

        mockMvc.perform(get("/api/businesses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Test Business"));
    }

    // ✅ Test Update Business
    @Test
    void testUpdateBusiness() throws Exception {
        BusinessDTO updated = new BusinessDTO();
        updated.setId(1L);
        updated.setName("Updated Business");
        updated.setType("E-commerce");

        Mockito.when(businessService.updateBusiness(eq(1L), any(BusinessDTO.class)))
                .thenReturn(updated);

        mockMvc.perform(put("/api/businesses/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Business"));
    }

    // ✅ Test Delete Business
    @Test
    void testDeleteBusiness() throws Exception {
        Mockito.doNothing().when(businessService).deleteBusiness(1L);

        mockMvc.perform(delete("/api/businesses/1"))
                .andExpect(status().isNoContent());
    }
}
