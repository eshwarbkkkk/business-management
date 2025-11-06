package com.saasapp.business_management.service;

import com.saasapp.business_management.dto.AppUserDTO;
import com.saasapp.business_management.entity.AppUser;
import com.saasapp.business_management.exception.UserNotFoundException;
import com.saasapp.business_management.repository.AppUserRepository;
import jakarta.validation.constraints.Min;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AppUserService {

    private static final Logger logger = LoggerFactory.getLogger(AppUserService.class);

    private AppUserRepository appUserRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public AppUserService(AppUserRepository appUserRepository){
        this.appUserRepository = appUserRepository;
    }
    public String signup(String name, String email, String password){
        if (appUserRepository.findByEmail(email).isPresent()){
            return "Email already registered";
        }
        AppUser user = new AppUser();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        appUserRepository.save(user);
        return "Signup successful for: "+name;
    }

    public String login(String email,String password){
//        return appUserRepository.findByEmail(email)
//                .map(user -> passwordEncoder.matches(password, user.getPassword()))
//                ? "Login successful for: " + user.getName()
//                : " Invalid passowrd!")
//        .orElse("User not found!");

         Optional<AppUser> user = appUserRepository.findByEmail(email);
         if(user.isPresent()){
             if(passwordEncoder.matches(password,user.get().getPassword())){
                 return "Login successgul for: "+user.get().getName();
             }
             else{
                 return "Invalid password!";
             }
         }else{
             return " User not found! ";
         }
    }


    private AppUserDTO convertToDTO(AppUser user){
        return new AppUserDTO(user.getId(),user.getName(),user.getEmail());
    }

    private List<AppUserDTO> convertToDTOList(List<AppUser> users){
        return users.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<AppUserDTO> getAllUser() {
        logger.debug("Fetching all Users form database");
        return convertToDTOList(appUserRepository.findAll());
    }

    public AppUserDTO getUserById(@Min(value = 1) Long id) {
        logger.debug("Fetching user by ID : {}",id);
        Optional<AppUser> user = appUserRepository.findById(id);
        return convertToDTO(user.orElseThrow(()->new UserNotFoundException("User not found with this Id: "+id)));
    }

    public AppUserDTO createUser(AppUser user) {
        logger.debug("Saving new user: {}",user.getEmail());
        return convertToDTO(appUserRepository.save(user));
    }

    public AppUserDTO updateUser(Long id, AppUser userDetails) {
        logger.debug("Updating user with ID {}",id);
        return appUserRepository.findById(id)
                .map(user -> {
                    user.setName(userDetails.getName());
                    user.setEmail(userDetails.getEmail());
                    return convertToDTO(appUserRepository.save(user));
                })
                .orElseThrow(()->new UserNotFoundException("User not found with this Id: "+id));

    }

    public void deleteUser(Long id) {
        logger.debug("Deleting user with ID {}", id);
        if (appUserRepository.existsById(id)) {
            appUserRepository.deleteById(id);
            logger.debug("Deleted user with ID {}", id);
            return; // ✅ prevent throwing exception
        }
        throw new UserNotFoundException("User not found with this id: "+id);
    }

    public boolean checkPassword(String raw, String encoded) {
        return passwordEncoder.matches(raw, encoded);
    }

}
