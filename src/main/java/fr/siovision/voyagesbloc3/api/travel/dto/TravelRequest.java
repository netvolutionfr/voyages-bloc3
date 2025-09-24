package fr.siovision.voyagesbloc3.api.travel.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TravelRequest(
        @NotBlank String title,
        String description,
        @NotNull @DecimalMin("0.0")BigDecimal price,
        @NotNull LocalDate startDate,
        @NotNull LocalDate endDate,
        Long sectionId
        ) {
}
