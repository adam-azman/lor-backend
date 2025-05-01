package edu.manipal.cse.alumni.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="UNIVERSITY")
public class University {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="registration_id", nullable = false)
    private String registrationId;

    @Column(name="university_id")
    private String universityId;

    @Column(name="program_name")
    private String programName;
}
