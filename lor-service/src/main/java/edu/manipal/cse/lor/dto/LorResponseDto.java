package edu.manipal.cse.lor.dto;


import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LorResponseDto {
    private int requestId;
    private String registrationId;
    private LocalDate requestDate;
    private String facultyId;
    private String status;
}
