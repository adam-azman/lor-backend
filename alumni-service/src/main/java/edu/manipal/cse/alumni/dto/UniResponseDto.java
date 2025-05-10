package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UniResponseDto {
    private Long id;
    private String registrationId;
    private String universityId;
    private String programName;
    private LocalDate requestDate;
}
