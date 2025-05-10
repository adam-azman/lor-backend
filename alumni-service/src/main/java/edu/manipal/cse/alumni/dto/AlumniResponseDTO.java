package edu.manipal.cse.alumni.dto;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlumniResponseDTO {
    private String registrationId;
    private String dateOfBirth;
    private String firstName;
    private String lastName;
    private String learnerMailAddress;
    private String personalMail;
    private String mobileNumber;
    private String status;
//    private String isEmployed;
}
