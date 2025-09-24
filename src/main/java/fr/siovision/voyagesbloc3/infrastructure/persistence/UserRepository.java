package fr.siovision.voyagesbloc3.infrastructure.persistence;

import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
