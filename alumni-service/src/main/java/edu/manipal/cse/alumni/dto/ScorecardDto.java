package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileDto {
    @NotBlank(message = "Registration id is required")
    private String registrationId;
    @NotBlank(message = "Title is required")
    private String title;

    private String scorecardType;
    @NotNull(message = "File absent")
    private MultipartFile file;
}
