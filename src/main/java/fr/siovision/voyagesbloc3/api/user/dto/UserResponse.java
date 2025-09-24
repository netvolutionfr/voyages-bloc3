package fr.siovision.voyagesbloc3.api.user.dto;

public record UserResponse(
        Long id,
        String username,
        String role
) {
}
