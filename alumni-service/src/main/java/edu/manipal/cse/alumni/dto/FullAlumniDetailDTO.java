package edu.manipal.cse.alumni.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FullAlumniDetailDTO {
    private AlumniResponseDTO alumni;
    private EmploymentDetailDTO employment;
    private List<ScorecardResponseDTO> scorecards;
    private List<UniversityResponseDTO> universities;
}
