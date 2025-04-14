package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UniRequestDto {
    @NotBlank(message = "registrationId is required")
    public String registrationId;
    @NotBlank(message = "universityId is required ")
    public String universityId;
    @NotBlank(message="programName is required")
    public String programName;
}
