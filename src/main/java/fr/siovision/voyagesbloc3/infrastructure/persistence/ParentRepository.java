package fr.siovision.voyagesbloc3.infrastructure.persistence;

import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.ParentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParentRepository extends JpaRepository<ParentEntity, Long> {
}
