package edu.manipal.cse.alumni.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScorecardResponseDto {
    private Long id;
    private String registrationId;
    private String title;
    private String scorecardType;
    private String filePath;
    private LocalDate requestDate;
}
