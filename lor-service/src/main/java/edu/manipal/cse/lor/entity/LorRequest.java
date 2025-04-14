package edu.manipal.cse.lor.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="lor_request")
public class LorRequest {
    @Id
    private int requestId;

    @Column(name="registration_id")
    private String registrationId;

    @Column(name="faculty_id")
    private String facultyId;

    @Column(name="status")
    private String status;

    @Column(name="request_date")
    private LocalDate requestDate;

}
