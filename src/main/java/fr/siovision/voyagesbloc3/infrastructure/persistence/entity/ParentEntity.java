package fr.siovision.voyagesbloc3.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parents")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ParentEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;

    // link to student (one parent -> one student in this simplified model)
    @OneToOne
    @JoinColumn(name = "student_id")
    private StudentEntity student;
}