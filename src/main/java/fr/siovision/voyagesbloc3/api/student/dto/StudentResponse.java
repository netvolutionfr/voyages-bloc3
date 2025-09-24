package fr.siovision.voyagesbloc3.api.student.dto;

public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        Long sectionId,
        String sectionName
) {
}
