package edu.manipal.cse.alumni.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumniRequestDto {

    @NotBlank(message="Registration ID is required")
    private String registrationId;

    @NotBlank(message = "Date of Birth is required")
    @Pattern(regexp = "\\d{2}/\\d{2}/\\d{4}", message = "Date of Birth must be in valid format")
    private String dateOfBirth;
}
