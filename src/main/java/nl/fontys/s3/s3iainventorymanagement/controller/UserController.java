package nl.fontys.s3.s3iainventorymanagement.controller;

import lombok.RequiredArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.UserService;
import nl.fontys.s3.s3iainventorymanagement.config.security.token.AccessToken;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.UpdatePasswordRequest;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.UserDto;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.UserMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.security.RolesAllowed;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
//@RolesAllowed("ADMIN") // Restrict access to only admins
public class UserController {

    private final UserService userService;

    @RolesAllowed({"ADMIN"})
    @PostMapping()
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        User user = UserMapper.toDomainFromDto(userDto);
        user = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toDtoFromDomain(user));
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> getCurrentUser(Authentication authentication) {
        AccessToken accessToken = (AccessToken) authentication.getDetails();
        String email = accessToken.getSubject();
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(UserMapper.toDtoFromDomain(user));
    }

    @GetMapping("{email}")
    public ResponseEntity<UserDto> getUser(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(UserMapper.toDtoFromDomain(user));
    }
    @RolesAllowed({"ADMIN"})
    @GetMapping()
    public ResponseEntity<List<UserDto>> getUsers() {
        List<User> users = userService.getUsers();
        List<UserDto> userDtos = users.stream()
                .map(UserMapper::toDtoFromDomain)
                .toList();
        return ResponseEntity.ok(userDtos);
    }

    @PutMapping("{email}")
    public ResponseEntity<UserDto> updateUser(@PathVariable String email, @RequestBody UserDto userDto) {
        User user = UserMapper.toDomainFromDto(userDto);
        user.setEmail(email); // Ensure the correct email is set
        User updatedUser = userService.updateUser(user);
        return ResponseEntity.ok(UserMapper.toDtoFromDomain(updatedUser));
    }

    @RolesAllowed({"ADMIN"})
    @DeleteMapping("{email}")
    public ResponseEntity<Void> deleteUser(@PathVariable String email) {
        userService.deleteUser(email);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/password")
    public ResponseEntity<Void> updatePassword(@RequestBody UpdatePasswordRequest request, Authentication authentication) {

        AccessToken accessToken = (AccessToken) authentication.getDetails();
        String userEmail = accessToken.getSubject();

        userService.updatePassword(
                userEmail,
                request.getOldPassword(),
                request.getNewPassword()
        );
        return ResponseEntity.noContent().build();
    }

}
