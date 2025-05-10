package edu.manipal.cse.alumni.controller;

import edu.manipal.cse.alumni.dto.ApiResponseDTO;
import edu.manipal.cse.alumni.dto.ErrorResponseDTO;
import edu.manipal.cse.alumni.dto.UniversityRequestDTO;
import edu.manipal.cse.alumni.dto.UniversityResponseDTO;
import edu.manipal.cse.alumni.service.UniversityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/alumni/university")
@Validated
@Tag(name = "University", description = "Endpoints for managing alumni university/program requests")
public class UniversityController {
    public final UniversityService universityService;
    public UniversityController(UniversityService universityService){
        this.universityService=universityService;
    }
    @Operation(summary = "Submit university request", description = "Submits a university/program request for an alumni.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Added university request successfully")
})
@PostMapping("/submit")
public ResponseEntity<?> submitUniRequest(@Valid @RequestBody UniversityRequestDTO requestDto){
        UniversityResponseDTO response=universityService.sumbitUniversity(requestDto);
        return ResponseEntity.ok(new ApiResponseDTO(200,"Added university request successfully",response));
    }
    @Operation(summary = "Fetch university requests", description = "Fetches university/program requests for an alumni by registration ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Fetched university requests successfully"),
    @ApiResponse(responseCode = "400", description = "Registration ID is required")
})
@GetMapping("/fetch/{registrationId}")
public ResponseEntity<?> fetchUniRequests(@PathVariable String registrationId) {
//        if (registrationId == null || registrationId.trim().isEmpty()){
//            Map<String, String> errorDetails = Map.of("registrationId", "This field is required");
//            return ResponseEntity.badRequest().body(
//                    new ErrorResponseDTO(400,"Registration ID is required",errorDetails)
//            );
//        }
        List<UniversityResponseDTO> response = universityService.getUniversitiesByRegistrationId(registrationId);
        return ResponseEntity.ok(new ApiResponseDTO(200, "Fetched university requests successfully", response));
    };

    @Operation(summary = "Delete university request", description = "Deletes a university/program request by its ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Deleted university successfully"),
    @ApiResponse(responseCode = "404", description = "University not found or error occurred")
})
@DeleteMapping("/delete/{id}")
public ResponseEntity<?> deleteUniversity(@PathVariable Long id){
//        try{
        UniversityResponseDTO deleteUni=universityService.deleteUniversity(id);
        return ResponseEntity.ok(new ApiResponseDTO(200,"Deleted university successfully",deleteUni));


//        catch (RuntimeException e) {
//            return ResponseEntity.status(404).body(new ErrorResponseDTO(404,"oops... something went wrong",e.getMessage()));
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body(new ErrorResponseDTO(500, "Internal Server Error", e.getMessage()));
//        }
    }

}
