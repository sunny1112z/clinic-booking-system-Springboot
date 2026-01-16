package com.clinic_booking_system.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateUserRequest {

    @NotBlank
    @Pattern(
            regexp = "^[\\p{L}\\s]+$",
            message = "Full name must not contain numbers or special characters"
    )
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(
            regexp = "^(0[0-9]{9})$",
            message = "Phone number must contain exactly 10 digits"
    )
    private String phone;

    @NotNull
    @Past
    private LocalDate dateOfBirth;
}
