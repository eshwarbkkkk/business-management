package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.BusinessDTO;
import com.saasapp.business_management.entity.Business;
import com.saasapp.business_management.exception.BusinessNotFoundException;
import com.saasapp.business_management.repository.BusinessRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class BusinessServiceImpl implements BusinessService {

//   private static final Logger logger = (Logger) LoggerFactory.getLogger(BusinessService.class);


    private final BusinessRepository businessRepository;
    @Autowired
    public BusinessServiceImpl(BusinessRepository businessRepository){
        this.businessRepository=businessRepository;
    }

    @Override
    public BusinessDTO createBusiness(BusinessDTO businessDTO) {
//        logger.info("Creating new Business");
        Business business = mapToEntity(businessDTO);
        Business saved = businessRepository.save(business);
        return mapToDTO(saved);
    }

    @Override
    public BusinessDTO getBusinessById(Long id) {
        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new BusinessNotFoundException(id));
        return mapToDTO(business);
    }

    @Override
    public List<BusinessDTO> getAllBusinesses() {
        return businessRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BusinessDTO updateBusiness(Long id, BusinessDTO businessDTO) {
        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new BusinessNotFoundException(id));

        business.setName(businessDTO.getName());
        business.setType(businessDTO.getType());
        business.setAddress(businessDTO.getAddress());
        business.setEmail(businessDTO.getEmail());
        business.setPhoneNumber(businessDTO.getPhoneNumber());

        Business updated = businessRepository.save(business);
        return mapToDTO(updated);
    }

    @Override
    public void deleteBusiness(Long id) {
        if (!businessRepository.existsById(id)) {
            throw new BusinessNotFoundException(id);
        }
        businessRepository.deleteById(id);
    }

    // 🔹 Helper method: Entity -> DTO
    private BusinessDTO mapToDTO(Business business) {
        BusinessDTO dto = new BusinessDTO();
        dto.setId(business.getId());
        dto.setName(business.getName());
        dto.setType(business.getType());
        dto.setAddress(business.getAddress());
        dto.setEmail(business.getEmail());
        dto.setPhoneNumber(business.getPhoneNumber());
        dto.setCreatedDate(business.getCreatedDate()); // ✅ Added
        return dto;
    }

    // 🔹 Helper method: DTO -> Entity
    private Business mapToEntity(BusinessDTO dto) {
        Business business = new Business();
        business.setName(dto.getName());
        business.setType(dto.getType());
        business.setAddress(dto.getAddress());
        business.setEmail(dto.getEmail());
        business.setPhoneNumber(dto.getPhoneNumber());
        return business;
    }
}

