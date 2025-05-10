package edu.manipal.cse.alumni.controller;

import edu.manipal.cse.alumni.dto.*;
import edu.manipal.cse.alumni.service.AlumniService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Alumni", description = "Endpoints for alumni search and update operations")
public class AlumniController {

    private final AlumniService alumniService;

    public AlumniController(AlumniService alumniService) {
        this.alumniService = alumniService;
    }

    @GetMapping("/alumni-detail/{id}")
    public ResponseEntity<?> getAlumniDetail(@PathVariable String id) {
        try {
            AlumniResponseDto responseDto = alumniService.GetAlumniByRegistrationId(id);
            return ResponseEntity.ok(new ApiResponseDto(200, "Fetched Alumni Information successfully", responseDto));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ErrorResponseDto(404, "No records found", Collections.singletonList(e.getMessage()))
            );
        }
    }

    @Operation(summary = "Search alumni by registration ID and date of birth", description = "Returns alumni details if registration ID and date of birth match.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Alumni found"),
    @ApiResponse(responseCode = "404", description = "No records found")
})
@PostMapping("/alumni-search")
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

    @Operation(summary = "Update alumni details", description = "Updates alumni information by registration ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Alumni updated successfully"),
    @ApiResponse(responseCode = "404", description = "No records found")
})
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

    @GetMapping("/full-detail/{id}")
    public ResponseEntity<?> fetchFullDetail(@PathVariable String id) {
        FullAlumniDetailDto detail = alumniService.fetchFullDetail(id);
        if (detail == null || detail.getAlumni() == null) {
            return ResponseEntity.ok(new ApiResponseDto(200, "No full alumni details found", null));
        }
        return ResponseEntity.ok(new ApiResponseDto(200, "Full alumni details retrieved successfully", detail));
    }
}
