package edu.manipal.cse.lor.dto;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileDto {
    private String title;
    private MultipartFile file;
}
