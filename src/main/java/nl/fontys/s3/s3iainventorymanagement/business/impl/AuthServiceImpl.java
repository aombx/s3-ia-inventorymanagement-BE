package nl.fontys.s3.s3iainventorymanagement.business.impl;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.AuthService;
import nl.fontys.s3.s3iainventorymanagement.config.security.token.AccessToken;
import nl.fontys.s3.s3iainventorymanagement.config.security.token.AccessTokenEncoder;
import nl.fontys.s3.s3iainventorymanagement.config.security.token.impl.AccessTokenImpl;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginRequest;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginResponse;
import nl.fontys.s3.s3iainventorymanagement.domain.User;
import nl.fontys.s3.s3iainventorymanagement.exception.AuthenticationException;
import nl.fontys.s3.s3iainventorymanagement.persistence.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenEncoder accessTokenEncoder;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        // Validate user by email instead of username
        User user = userRepository.findByEmail(loginRequest.getUsername()) // Username represents email here
                .orElseThrow(() -> new AuthenticationException("Invalid email or password"));

        // Check the password
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new AuthenticationException("Invalid email or password");
        }

        // Generate JWT Access Token
        AccessToken accessToken = new AccessTokenImpl(
                user.getEmail(),
                user.getId(),
                user.getRole().toString()
        );

        String token = accessTokenEncoder.encode(accessToken);

        // Return the token in response
        return LoginResponse.builder()
                .accessToken(token)
                .build();
    }
}
