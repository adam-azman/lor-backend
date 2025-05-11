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
@Table(name="ALUMNI_EMPLOYMENT")
@Builder

public class EmploymentDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="registration_id",nullable = false,unique = true)
    private String registrationId;
    @Column(name="employment_status")
    private String employmentStatus;
    @Column(name = "work_title")
    private String workTitle;
    @Column(name = "company_name")
    private String companyName;
    @Column(name = "work_industry")
    private String workIndustry;
    @Column(name = "work_details",columnDefinition = "TEXT")
    private String workDetails;//for "self-employed"
}
