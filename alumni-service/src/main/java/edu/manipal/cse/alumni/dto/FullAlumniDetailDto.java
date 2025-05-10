package edu.manipal.cse.alumni.dto;

import java.util.List;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FullAlumniDetailDto {
    private AlumniResponseDto alumni;
    private EmploymentDetailDto employment;
    private List<ScorecardResponseDto> scorecards;
    private List<UniResponseDto> universities;
}
