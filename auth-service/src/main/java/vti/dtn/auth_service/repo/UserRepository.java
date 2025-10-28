package vti.dtn.auth_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vti.dtn.auth_service.entity.UserEntity;

import java.util.Optional;

@Repository
//JpaRepository<UserEntity, Long>: kieu du lieu cua Userentity
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity>findByEmail(String email);
    Optional<UserEntity>findByUsername(String username);
}
