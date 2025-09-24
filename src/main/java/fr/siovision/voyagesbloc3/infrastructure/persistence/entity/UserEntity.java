package fr.siovision.voyagesbloc3.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String displayName;

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        STUDENT, PROF, ADMIN, PARENT
    }

    // optional link to student or parent id for simple mapping (nullable)
    @OneToOne(cascade = CascadeType.ALL)
    private StudentEntity linkedStudent;

    @OneToOne(cascade = CascadeType.ALL)
    private ParentEntity linkedParent;
}