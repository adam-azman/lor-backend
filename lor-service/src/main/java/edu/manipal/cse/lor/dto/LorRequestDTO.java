package edu.manipal.cse.lor.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LorRequestDTO {
    @NotBlank(message="registrationId is required and must be in a valid format")
    private String registrationId;
    @NotBlank(message="facultyId is required and must be in valid format")
    private String facultyId;
    @NotBlank(message="draft LoR is required")
    private String draftLor;
}
