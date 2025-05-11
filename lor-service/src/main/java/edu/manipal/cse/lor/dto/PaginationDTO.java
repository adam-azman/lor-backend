package edu.manipal.cse.lor.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginationDTO {
    private long total;
    private int per_page;
    private int current_page;
    private int total_page;
}
