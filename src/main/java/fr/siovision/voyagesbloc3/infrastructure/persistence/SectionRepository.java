package fr.siovision.voyagesbloc3.infrastructure.persistence;

import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.SectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectionRepository extends JpaRepository<SectionEntity, Long> {}