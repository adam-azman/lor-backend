package edu.manipal.cse.lor.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UniRequestDto {
    @NotBlank(message = "registrationId is required")
    public String registrationId;
    @NotBlank(message = "universityId is required ")
    public String universityId;
    @NotBlank(message = "programName is required ")
    public String programName;
}
