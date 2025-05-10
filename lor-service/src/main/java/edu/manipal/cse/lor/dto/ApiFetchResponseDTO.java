package edu.manipal.cse.lor.dto;

import lombok.*;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiFetchResponseDTO {
    private boolean success;
    private int status;
    private String message;
    private List<LorResponseDTO> data;
    private PaginationDTO pagination;
    private Object errors;
    private Instant timestamp;

    public ApiFetchResponseDTO(int status, String message, List<LorResponseDTO> data, PaginationDTO pagination){
        this.success=true;
        this.status=status;
        this.message=message;
        this.data=data;
        this.pagination=pagination;
        this.errors=null;
        this.timestamp=Instant.now();
    }
}
