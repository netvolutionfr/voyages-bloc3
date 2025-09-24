package fr.siovision.voyagesbloc3.api.travel.dto;

public record TravelResponse(
        Long id,
        String title,
        String description,
        java.math.BigDecimal price,
        java.time.LocalDate startDate,
        java.time.LocalDate endDate,
        Long sectionId,
        String sectionName
) {
}
