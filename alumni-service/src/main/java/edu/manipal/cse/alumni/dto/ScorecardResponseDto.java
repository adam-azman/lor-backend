package edu.manipal.cse.alumni.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScorecardResponseDto {
    private Long id;
    private String registrationId;
    private String title;
    private String filePath;
}
