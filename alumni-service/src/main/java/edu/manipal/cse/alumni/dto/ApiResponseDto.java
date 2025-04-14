package edu.manipal.cse.alumni.dto;

import jakarta.validation.constraints.Null;
import lombok.*;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponseDto {
    private boolean success;
    private int status;
    private String message;
    private Object data;
    private Object error;
    private Instant timstamp;

    public ApiResponseDto(int status,String message,Object data){
        this.success=true;
        this.status=status;
        this.message=message;
        this.data=data;
        this.error= null;
        this.timstamp=Instant.now();

    }
}
