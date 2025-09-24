package fr.siovision.voyagesbloc3.api.student.dto;

public record StudentRequest(
        String firstName,
        String lastName,
        String email,
        Long sectionId
) {
}
