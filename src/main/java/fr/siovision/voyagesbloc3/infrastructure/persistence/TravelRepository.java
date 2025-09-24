package fr.siovision.voyagesbloc3.infrastructure.persistence;

import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.TravelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelRepository extends JpaRepository<TravelEntity, Long> {}