package nl.fontys.s3.s3iainventorymanagement.presistance;

import nl.fontys.s3.s3iainventorymanagement.presistance.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import java.util.Optional;

public interface UserJPARepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);

    @Modifying
    @Transactional
    @Query("DELETE FROM UserEntity u WHERE u.email = :email")
    void deleteByEmail(@Param("email") String email);

    boolean existsByEmail(String email);
}
