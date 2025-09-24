package fr.siovision.voyagesbloc3.api.user.dto;

public record UserRequest(
        String username,
        String password,
        String role
) {
}
