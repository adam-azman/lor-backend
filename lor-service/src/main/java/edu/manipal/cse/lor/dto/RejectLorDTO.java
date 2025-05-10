package edu.manipal.cse.lor.dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RejectLorDTO {
    private String requestId;
    private String rejectionRemarks;
}