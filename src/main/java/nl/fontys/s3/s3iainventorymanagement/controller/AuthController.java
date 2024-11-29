package nl.fontys.s3.s3iainventorymanagement.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginRequest;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LoginResponse;
import nl.fontys.s3.s3iainventorymanagement.business.impl.AuthServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthServiceImpl authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
        // Delegate login logic to AuthService
         LoginResponse response = authService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}
