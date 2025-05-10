package edu.manipal.cse.lor.dto;


import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LorResponseDto {
    private String requestId;
    private String registrationId;
    private LocalDate requestDate;
    private String facultyId;
    private String draftLor;
    private String rejectionRemarks;
    private String finalLor;
    private String status;
}
