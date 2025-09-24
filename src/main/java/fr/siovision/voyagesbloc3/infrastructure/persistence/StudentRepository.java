package fr.siovision.voyagesbloc3.infrastructure.persistence;

import fr.siovision.voyagesbloc3.infrastructure.persistence.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}
