package edu.manipal.cse.alumni.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UniversityResponseDTO {
    private Long id;
    private String registrationId;
    private String universityId;
    private String programName;
    private LocalDate requestDate;
}
