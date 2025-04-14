package edu.manipal.cse.lor.dto;

import lombok.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiFetchResponseDto {
    private boolean success;
    private int status;
    private String message;
    private List<LorResponseDto> data;
    private PaginationDto pagination;
    private Object errors;
    private Instant timestamp;

    public ApiFetchResponseDto(int status,String message,List<LorResponseDto> data,PaginationDto pagination){
        this.success=true;
        this.status=status;
        this.message=message;
        this.data=data;
        this.pagination=pagination;
        this.errors=null;
        this.timestamp=Instant.now();
    }
}
