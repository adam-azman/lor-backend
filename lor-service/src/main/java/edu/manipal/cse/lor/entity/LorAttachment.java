package edu.manipal.cse.lor.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "lor_attachment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LorAttachment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registration_id", nullable = false)
    @Setter
    private String registrationId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "file_path", nullable = false)
    private String filePath;
}
