package edu.manipal.cse.alumni.dto;

import lombok.*;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponseDTO {
    private boolean success;
    private int status;
    private String message;
    private Object data;
    private Object error;
    private Instant timstamp;

    public ApiResponseDTO(int status, String message, Object data){
        this.success=true;
        this.status=status;
        this.message=message;
        this.data=data;
        this.error= null;
        this.timstamp=Instant.now();

    }
}
