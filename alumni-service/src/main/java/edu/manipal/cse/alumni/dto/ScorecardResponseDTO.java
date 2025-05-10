package edu.manipal.cse.alumni.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScorecardResponseDTO {
    private Long id;
    private String registrationId;
    private String title;
    private String scorecardType;
    private String filePath;
    private LocalDate requestDate;
}
