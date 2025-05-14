package edu.manipal.cse.lor.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RejectLorDTO {
    @NotBlank(message = "registrationId is required and must be in valid format")
    private String requestId;
    @NotBlank(message="Rejection remarks is required")
    private String rejectionRemarks;
}