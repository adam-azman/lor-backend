package edu.manipal.cse.alumni.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="SCORECARD")
@Builder


public class Scorecard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="registration_id",nullable = false)
    private String registrationId;

    @Column(name="title")
    private String title;

    @Column(name="file_path")
    private String filePath;
}
