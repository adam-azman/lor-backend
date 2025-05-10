package edu.manipal.cse.lor.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LorStatusUpdateDto {
    @NotNull(message = "Request ID is required")
    private Integer requestId;
    private String rejectionRemarks;
    private String finalLor;
    private String status;
}
