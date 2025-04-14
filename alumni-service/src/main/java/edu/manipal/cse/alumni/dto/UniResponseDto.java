package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UniResponseDto {
    public Long id;
    public String registrationId;
    public String universityId;
    public String programName;
}
