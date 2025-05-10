package edu.manipal.cse.lor.dto;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FetchLorResponseDTO {

    private List<LorResponseDTO> data;
    private PaginationDTO pagination;


}
