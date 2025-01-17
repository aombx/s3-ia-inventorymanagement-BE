package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.domain.User;
import nl.fontys.s3.s3iainventorymanagement.exception.InvalidCredentialsException;
import nl.fontys.s3.s3iainventorymanagement.exception.UserNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.UserRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .email("test@example.com")
                .name("Test User")
                .password("password")
                .role(Role.ADMIN)
                .build();
    }

    @Test
    void testCreateUser_Success() {
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User createdUser = userService.createUser(user);

        assertNotNull(createdUser);
        assertEquals("encodedPassword", createdUser.getPassword());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testUpdateUser_Success() {
        when(userRepository.update(any(User.class))).thenReturn(user);

        User updatedUser = userService.updateUser(user);

        assertNotNull(updatedUser);
        assertEquals("test@example.com", updatedUser.getEmail());
        verify(userRepository).update(any(User.class));
    }

    @Test
    void testGetUserByEmail_Success() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));

        User foundUser = userService.getUserByEmail("test@example.com");

        assertNotNull(foundUser);
        assertEquals("test@example.com", foundUser.getEmail());
    }

    @Test
    void testGetUserByEmail_NotFound() {
        when(userRepository.findByEmail("unknown@example.com")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getUserByEmail("unknown@example.com"));
    }

    @Test
    void testGetUsers() {
        List<User> users = List.of(user);
        when(userRepository.findAll()).thenReturn(users);

        List<User> result = userService.getUsers();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("test@example.com", result.get(0).getEmail());
        verify(userRepository).findAll();
    }

    @Test
    void testDeleteUser_Success() {
        doNothing().when(userRepository).deleteByEmail("test@example.com");

        userService.deleteUser("test@example.com");

        verify(userRepository).deleteByEmail("test@example.com");
    }

    @Test
    void testUpdatePassword_Success() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("oldPassword", "password")).thenReturn(true);
        when(passwordEncoder.encode("newPassword")).thenReturn("encodedNewPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        userService.updatePassword("test@example.com", "oldPassword", "newPassword");

        verify(userRepository).save(any(User.class));
        assertEquals("encodedNewPassword", user.getPassword());
    }

    @Test
    void testUpdatePassword_UserNotFound() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.updatePassword("test@example.com", "oldPassword", "newPassword"));
    }

    @Test
    void testUpdatePassword_InvalidOldPassword() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongOldPassword", "password")).thenReturn(false);

        InvalidCredentialsException exception = assertThrows(InvalidCredentialsException.class, () ->
                userService.updatePassword("test@example.com", "wrongOldPassword", "newPassword")
        );

        assertEquals("Current password is incorrect", exception.getMessage());
    }
}
