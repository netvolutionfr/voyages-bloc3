package fr.siovision.voyagesbloc3.api.parent.dto;

public record ParentResponse (
        Long id,
        String firstName,
        String lastName,
        String email,
        Long studentId,
        String studentFirstName,
        String studentLastName
){}
