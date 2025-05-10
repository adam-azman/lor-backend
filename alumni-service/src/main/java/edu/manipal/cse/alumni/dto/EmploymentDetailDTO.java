package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmploymentDetailDTO {
    @NotNull(message="RegistrationId is required")
    private String registrationId;
    @NotBlank(message="Employment status is required")
    private String employmentStatus;
    private String workTitle;
    private String companyName;
    private String workIndustry;
    private String workDetails;
}
