package com.saasapp.business_management.service;
import com.saasapp.business_management.dto.AppUserDTO;
import com.saasapp.business_management.entity.AppUser;
import com.saasapp.business_management.exception.UserNotFoundException;
import com.saasapp.business_management.repository.AppUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class AppUserServiceTest {
    @Mock private AppUserRepository appUserRepository;
    @InjectMocks private AppUserService appUserService;
    private AppUser user1; private AppUser user2;
    @BeforeEach void setUp() {
        MockitoAnnotations.openMocks(this);
        user1 = new AppUser();
        user1.setId(1L);
        user1.setName("Eshwar");
        user1.setEmail("eshwar@example.com");
        user2 = new AppUser();
        user2.setId(2L);
        user2.setName("John");
        user2.setEmail("john@example.com");
    }
    @Test void testGetAllUser() {
        when(appUserRepository.findAll()).thenReturn(Arrays.asList(user1, user2));
        List<AppUserDTO> users = appUserService.getAllUser();
        assertEquals(2, users.size());
        assertEquals("Eshwar", users.get(0).getName()); verify(appUserRepository, times(1)).findAll();
    }
    @Test void testGetUserById_Success() {
        when(appUserRepository.findById(1L)).thenReturn(Optional.of(user1));
        AppUserDTO dto = appUserService.getUserById(1L);
        assertEquals("Eshwar", dto.getName());
        verify(appUserRepository, times(1)).findById(1L);
    }
    @Test void testGetUserById_NotFound() {
        when(appUserRepository.findById(3L)).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class, () -> appUserService.getUserById(3L));
        verify(appUserRepository, times(1)).findById(3L);
    }
    @Test void testCreateUser() {
        when(appUserRepository.save(user1)).thenReturn(user1);
        AppUserDTO dto = appUserService.createUser(user1);
        assertEquals("Eshwar", dto.getName());
        verify(appUserRepository, times(1)).save(user1);
    }
    @Test void testUpdateUser_Success() {
        AppUser updatedUser = new AppUser();
        updatedUser.setName("Eshwar BK");
        updatedUser.setEmail("eshwarbk@example.com");
        when(appUserRepository.findById(1L)).thenReturn(Optional.of(user1));
        when(appUserRepository.save(any(AppUser.class))).thenReturn(updatedUser);
        AppUserDTO dto = appUserService.updateUser(1L, updatedUser);
        assertEquals("Eshwar BK", dto.getName());
        verify(appUserRepository, times(1)).findById(1L);
        verify(appUserRepository, times(1)).save(any(AppUser.class));
    }
    @Test
    void testDeleteUser_Success() {
        when(appUserRepository.existsById(1L)).thenReturn(true);

        appUserService.deleteUser(1L);

        verify(appUserRepository, times(1)).deleteById(1L);
    }


    @Test void testDeleteUser_NotFound() { when(appUserRepository.existsById(3L)).thenReturn(false);
        assertThrows(UserNotFoundException.class, () -> appUserService.deleteUser(3L));
        verify(appUserRepository, times(1)).existsById(3L);
    }
}
