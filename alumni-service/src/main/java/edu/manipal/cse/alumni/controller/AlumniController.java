package edu.manipal.cse.alumni.controller;

import edu.manipal.cse.alumni.dto.*;
import edu.manipal.cse.alumni.service.AlumniService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Collections;

@RestController
@RequestMapping("/api/v1/alumni")
@Validated
public class AlumniController {

    private final AlumniService alumniService;

    public AlumniController(AlumniService alumniService) {
        this.alumniService = alumniService;
    }

    @GetMapping("/alumni-search")
    public ResponseEntity<?> searchAlumni(@Valid @RequestBody AlumniRequestDto requestDto) {
        try {
            AlumniResponseDto responseDto = alumniService.findAlumniByRegistrationIdAndDateOfBirth(requestDto);
            return ResponseEntity.ok(new ApiResponseDto(200, "Fetched Alumni Information successfully", responseDto));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ErrorResponseDto(404, "No records found", Collections.singletonList(e.getMessage()))
            );
        }
    }
    @PutMapping("/alumni-update")
    public ResponseEntity<?> updateAlumni(@Valid @RequestBody AlumniUpdateRequestDto requestDto){
        try{
            UpdateResponseDto responseDto = alumniService.updateAlumniDetails(requestDto);
            return ResponseEntity.ok(new ApiResponseDto(200,"Updated Alumni Information successfull",responseDto));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ErrorResponseDto(404,"no records found",Collections.singletonList(e.getMessage()))
            );
        }
    }
}
