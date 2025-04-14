package edu.manipal.cse.lor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name="LOR_UNIVERSITY")
public class LorUniversity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registration_id",nullable = false)
    private String registrationId;

    @Column(name = "university_id")
    private String universityId;

    @Column(name = "program_name")
    private String programName;

}
