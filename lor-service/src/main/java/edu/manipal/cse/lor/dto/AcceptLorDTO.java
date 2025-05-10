package edu.manipal.cse.lor.dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AcceptLorDTO {
    private String requestId;
    private String finalLor;
}