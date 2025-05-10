package edu.manipal.cse.alumni.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Table(name = "alumni")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumni {
    @Id
    @Column(name = "registration_id", nullable = false, unique = true)
    private String registrationId;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "learner_mail_address")
    private String learnerMailAddress;

    @Column(name = "personal_mail")
    private String personalMail;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "status")
    private String status;

//    @Column(name = "is_employed")
//    private String isEmployed;
}
