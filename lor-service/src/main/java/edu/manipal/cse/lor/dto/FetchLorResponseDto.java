package edu.manipal.cse.lor.dto;
import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FetchLorResponseDto {

    private List<LorResponseDto> data;
    private PaginationDto pagination;


}
