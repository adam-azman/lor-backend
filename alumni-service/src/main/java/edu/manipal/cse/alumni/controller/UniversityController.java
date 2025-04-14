package edu.manipal.cse.alumni.controller;

import edu.manipal.cse.alumni.dto.ApiResponseDto;
import edu.manipal.cse.alumni.dto.ErrorResponseDto;
import edu.manipal.cse.alumni.dto.UniRequestDto;
import edu.manipal.cse.alumni.dto.UniResponseDto;
import edu.manipal.cse.alumni.service.UniversityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/alumni")
@Validated
public class UniversityController {
    public final UniversityService universityService;
    public UniversityController(UniversityService universityService){
        this.universityService=universityService;
    }
    @PostMapping("submit-uni-req")
    public ResponseEntity<?> sumbitUniRequest(@Valid @RequestBody UniRequestDto requestDto){
        UniResponseDto response=universityService.sumbitUniversity(requestDto);
        return ResponseEntity.ok(new ApiResponseDto(200,"Added university request successfully",response));
    }
    @GetMapping("fetch-uni-req")
    public ResponseEntity<?> fetchUniRequests(@RequestParam(required = false) String registrationId) {
        if (registrationId == null || registrationId.trim().isEmpty()){
            Map<String, String> errorDetails = Map.of("registrationId", "This field is required");
            return ResponseEntity.badRequest().body(
                    new ErrorResponseDto(400,"Registration ID is required",errorDetails)
            );
        }
        List<UniResponseDto> response = universityService.getUniversitiesByRegistrationId(registrationId);
        return ResponseEntity.ok(new ApiResponseDto(200, "Fetched university requests successfully", response));
    };

    @DeleteMapping("delete-uni/{id}")
    public ResponseEntity<?> deleteUniversity(@PathVariable Long id){
        try{
            UniResponseDto deleteUni=universityService.deleteUniversity(id);
            return ResponseEntity.ok(new ApiResponseDto(200,"Deleted university successfully",deleteUni));
        }

        catch (RuntimeException e) {
            return ResponseEntity.status(404).body(new ErrorResponseDto(404,"oops... something went wrong",e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ErrorResponseDto(500, "Internal Server Error", e.getMessage()));
        }
    }

}
