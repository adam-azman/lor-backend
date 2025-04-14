package edu.manipal.cse.lor.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UploadRequestDto {
    @NotBlank(message = "Registration id is required")
    private String registrationId;
    @NotEmpty(message = "At least one file must be uploaded")
    private List<FileDto> data;
}
