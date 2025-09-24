package fr.siovision.voyagesbloc3.api.parent.dto;

public record ParentRequest(
        String firstName,
        String lastName,
        String email,
        Long studentId
) {
}
