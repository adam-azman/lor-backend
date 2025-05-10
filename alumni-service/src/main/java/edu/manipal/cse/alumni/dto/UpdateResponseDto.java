package edu.manipal.cse.alumni.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateResponseDto {
    private String registrationId;
    private String personalMail;
    private String mobileNumber;
    private String status;
}
