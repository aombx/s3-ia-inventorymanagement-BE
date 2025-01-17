package nl.fontys.s3.s3iainventorymanagement.business.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.UserService;
import nl.fontys.s3.s3iainventorymanagement.domain.User;
import nl.fontys.s3.s3iainventorymanagement.exception.InvalidCredentialsException;
import nl.fontys.s3.s3iainventorymanagement.exception.UserNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User createUser(User user) {
        // Encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public User updateUser(User user) {
        return userRepository.update(user);
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email " + email + " not found"));
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(String email) {
        userRepository.deleteByEmail(email);
    }

    @Override
    @Transactional
    public void updatePassword(String email, String oldPassword, String newPassword) {

        User existingUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));

        if (!passwordEncoder.matches(oldPassword, existingUser.getPassword())) {
            throw new InvalidCredentialsException(HttpStatus.BAD_REQUEST, "Current password is incorrect");
        }

        String hashedPassword = passwordEncoder.encode(newPassword);
        existingUser.setPassword(hashedPassword);

        userRepository.save(existingUser);
    }
}
