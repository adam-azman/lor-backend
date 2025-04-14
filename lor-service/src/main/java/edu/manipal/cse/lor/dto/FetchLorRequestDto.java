package edu.manipal.cse.lor.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FetchLorRequestDto {
    @NotBlank(message = "registrationId is required and must be in valid format")
    private String registrationId;
}
