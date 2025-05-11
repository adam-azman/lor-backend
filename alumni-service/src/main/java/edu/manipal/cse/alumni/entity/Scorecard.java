package edu.manipal.cse.alumni.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="ALUMNI_SCORECARD")
@Builder


public class Scorecard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="registration_id",nullable = false)
    private String registrationId;

    @Column(name="scorecard_type")
    private String scorecardType;

    @Column(name="title")
    private String title;

    @Column(name="file_path")
    private String filePath;

    @Column(name="request_date")
    private LocalDate requestDate;
}
