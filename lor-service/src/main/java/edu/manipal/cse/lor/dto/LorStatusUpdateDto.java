package edu.manipal.cse.lor.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LorStatusUpdateDto {
    @NotNull(message = "Request ID is required")
    private Integer requestId;

    @NotBlank(message = "Status is required")
    private String status;
}
