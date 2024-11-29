package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.config.security.token.AccessToken;
import nl.fontys.s3.s3iainventorymanagement.config.security.token.AccessTokenEncoder;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginRequest;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginResponse;
import nl.fontys.s3.s3iainventorymanagement.domain.User;
import nl.fontys.s3.s3iainventorymanagement.exception.AuthenticationException;
import nl.fontys.s3.s3iainventorymanagement.presistance.UserRepository;
import nl.fontys.s3.s3iainventorymanagement.presistance.entity.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AccessTokenEncoder accessTokenEncoder;

    @InjectMocks
    private AuthServiceImpl authService;

    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .email("test@example.com")
                .password("encodedPassword")
                .role(Role.ADMIN)
                .build();
    }

    @Test
    void testLogin_Success() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password", "encodedPassword")).thenReturn(true);
        when(accessTokenEncoder.encode(any(AccessToken.class))).thenReturn("token");

        LoginRequest request = new LoginRequest("test@example.com", "password");
        LoginResponse response = authService.login(request);

        assertNotNull(response);
        assertEquals("token", response.getAccessToken());
    }

    @Test
    void testLogin_FailureInvalidEmail() {
        when(userRepository.findByEmail("invalid@example.com")).thenReturn(Optional.empty());

        LoginRequest request = new LoginRequest("invalid@example.com", "password");

        assertThrows(AuthenticationException.class, () -> authService.login(request));
    }

    @Test
    void testLogin_FailureIncorrectPassword() {
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

        LoginRequest request = new LoginRequest("test@example.com", "wrongPassword");

        assertThrows(AuthenticationException.class, () -> authService.login(request));
    }
}