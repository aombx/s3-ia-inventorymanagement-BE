package nl.fontys.s3.s3iainventorymanagement.persistence;

import nl.fontys.s3.s3iainventorymanagement.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByEmail(String email);
    User update(User user);
    void deleteByEmail(String email);
    List<User> findAll();
    boolean existsByEmail(String email);
}
