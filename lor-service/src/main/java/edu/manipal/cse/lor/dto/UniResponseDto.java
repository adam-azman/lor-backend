package edu.manipal.cse.lor.dto;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UniResponseDto {
    private List<UniRequestDto> data;
}
