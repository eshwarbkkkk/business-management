package com.saasapp.business_management.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saasapp.business_management.dto.AppUserDTO;
import com.saasapp.business_management.entity.AppUser;
import com.saasapp.business_management.exception.UserNotFoundException;
import com.saasapp.business_management.service.AppUserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AppUserController.class)
@AutoConfigureMockMvc(addFilters = false)  // ✅ DISABLE SECURITY FILTERS for unit tests
@ActiveProfiles("test")
class AppUserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // ✅ This is the key fix: Mocking the service layer so repository is not required
    @MockBean
    private AppUserService appUserService;

    @Autowired
    private ObjectMapper objectMapper;

    private AppUserDTO user1;
    private AppUserDTO user2;

    @BeforeEach
    void setup() {
        user1 = new AppUserDTO(1L, "Eshwar", "eshwar@example.com");
        user2 = new AppUserDTO(2L, "Alice", "alice@example.com");
    }

    @Test
    void testGetAllUsers() throws Exception {
        List<AppUserDTO> users = Arrays.asList(user1, user2);
        Mockito.when(appUserService.getAllUser()).thenReturn(users);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name").value("Eshwar"))
                .andExpect(jsonPath("$[1].email").value("alice@example.com"));
    }

    @Test
    void testGetUserById_Success() throws Exception {
        Mockito.when(appUserService.getUserById(1L)).thenReturn(user1);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Eshwar"))
                .andExpect(jsonPath("$.email").value("eshwar@example.com"));
    }

    @Test
    void testGetUserById_NotFound() throws Exception {
        Mockito.when(appUserService.getUserById(99L)).thenThrow(new UserNotFoundException(99L));

        mockMvc.perform(get("/api/users/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateUser() throws Exception {
        AppUser newUser = new AppUser();
        newUser.setName("Bob");
        newUser.setEmail("bob@example.com");

        AppUserDTO createdUser = new AppUserDTO(3L, "Bob", "bob@example.com");
        Mockito.when(appUserService.createUser(any(AppUser.class))).thenReturn(createdUser);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newUser)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.name").value("Bob"));
    }

    @Test
    void testUpdateUser() throws Exception {
        AppUser updateUser = new AppUser();
        updateUser.setName("UpdatedName");
        updateUser.setEmail("updated@example.com");

        AppUserDTO updatedUser = new AppUserDTO(1L, "UpdatedName", "updated@example.com");
        Mockito.when(appUserService.updateUser(anyLong(), any(AppUser.class))).thenReturn(updatedUser);

        mockMvc.perform(put("/api/users/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("UpdatedName"))
                .andExpect(jsonPath("$.email").value("updated@example.com"));
    }

    @Test
    void testDeleteUser_Success() throws Exception {
        Mockito.doNothing().when(appUserService).deleteUser(1L);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testDeleteUser_NotFound() throws Exception {
        Mockito.doThrow(new UserNotFoundException(99L)).when(appUserService).deleteUser(99L);

        mockMvc.perform(delete("/api/users/99"))
                .andExpect(status().isNotFound());
    }
}

