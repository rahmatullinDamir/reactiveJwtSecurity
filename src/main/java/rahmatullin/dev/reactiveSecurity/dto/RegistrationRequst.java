package rahmatullin.dev.reactiveSecurity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrationRequst (
        @NotBlank @Size(min = 3, max = 50) String username,
        @NotBlank @Size(min = 6) String password
) {}
