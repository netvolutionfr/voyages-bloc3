package fr.siovision.voyagesbloc3.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "travels")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class TravelEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private BigDecimal price;

    private LocalDate startDate;
    private LocalDate endDate;

    // relation vers section (simple @ManyToOne)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id")
    private SectionEntity section;
}