package nl.fontys.s3.s3iainventorymanagement.persistence.impl;

import lombok.RequiredArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.controller.mapper.UserMapper;
import nl.fontys.s3.s3iainventorymanagement.domain.User;
import nl.fontys.s3.s3iainventorymanagement.exception.UserNotFoundException;
import nl.fontys.s3.s3iainventorymanagement.persistence.UserJPARepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.UserRepository;
import nl.fontys.s3.s3iainventorymanagement.persistence.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserJPARepository userJPARepository;

    @Override
    public User save(User user) {
        UserEntity entity = UserMapper.toEntityFromDomain(user);
        UserEntity savedEntity = userJPARepository.save(entity);
        return UserMapper.toDomainFromEntity(savedEntity);
    }

    @Override
    public User update(User user) {
        UserEntity existingEntity = userJPARepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User with email " + user.getEmail() + " not found"));
        existingEntity.setName(user.getName());
        existingEntity.setPassword(user.getPassword());
        return UserMapper.toDomainFromEntity(userJPARepository.save(existingEntity));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJPARepository.findByEmail(email)
                .map(UserMapper::toDomainFromEntity);
    }

    @Override
    public void deleteByEmail(String email) {
        userJPARepository.deleteByEmail(email);
    }

    @Override
    public List<User> findAll() {
        return userJPARepository.findAll().stream()
                .map(UserMapper::toDomainFromEntity)
                .toList();
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJPARepository.existsByEmail(email);
    }
}
