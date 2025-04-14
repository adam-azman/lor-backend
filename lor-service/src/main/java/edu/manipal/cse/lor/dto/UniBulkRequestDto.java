package edu.manipal.cse.lor.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UniBulkRequestDto {
    @NotEmpty(message = "data must be present")
    @Valid
    @JsonProperty("data")
    private List<UniRequestDto> data;
}
