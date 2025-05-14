package edu.manipal.cse.auth_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorResponseDto {
    private boolean success;
    private int status;
    private String message;
    private Object data;
    private Object errors;
    private Instant timestamp;

    public ErrorResponseDto(int status, String message, Object errors) {
        this.success = false;
        this.status = status;
        this.message = message;
        this.data = null;
        this.errors = errors;
        this.timestamp = Instant.now();
    }
}
