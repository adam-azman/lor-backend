package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlumniUpdateRequestDTO {
    @NotBlank(message = "Registration ID is required")
    private String registrationId;

    @NotBlank(message="Personal mani is required.")
    @Email(message = "Personal mail must be a valid email address")
    private String personalMail;

    @NotBlank(message="Mobile number is required")
    private String mobileNumber;
}
