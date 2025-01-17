package nl.fontys.s3.s3iainventorymanagement.business;

import nl.fontys.s3.s3iainventorymanagement.domain.User;

import java.util.List;

public interface UserService {
    User createUser(User user);

    User updateUser(User user);

    User getUserByEmail(String email);

    List<User> getUsers();

    void deleteUser(String email);

    void updatePassword(String email, String oldPassword, String newPassword);
}
