package edu.manipal.cse.alumni.controller;


import edu.manipal.cse.alumni.dto.ApiResponseDTO;
import edu.manipal.cse.alumni.dto.EmploymentDetailDTO;
import edu.manipal.cse.alumni.service.EmploymentDetailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/alumni/employment")
@Tag(name = "Employment Details", description = "Endpoints for managing alumni employment details")
public class EmploymentDetailsController {
    @Autowired
    private EmploymentDetailService employmentDetailService;
    @Operation(summary = "Update employment details", description = "Updates employment details for an alumni.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Employment details updated successfully")
})
@PostMapping("/update")
public ResponseEntity<?> updateEmploymentDetails(@Valid @RequestBody EmploymentDetailDTO detailDto){
        EmploymentDetailDTO employmentDetailDto=employmentDetailService.updateEmploymentDetail(detailDto);
        return ResponseEntity.ok(new ApiResponseDTO(200, "Employment Details updated successfully", employmentDetailDto));
    }
    @Operation(summary = "Get employment details", description = "Fetches employment details for an alumni by registration ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Employment details retrieved successfully")
})
@GetMapping("/detail/{id}")
public ResponseEntity<?> getEmploymentDetails(@PathVariable String id){
        EmploymentDetailDTO detailDto=employmentDetailService.getEmploymentDetail(id);
        if (detailDto==null){
            return ResponseEntity.ok(new ApiResponseDTO(200, "No employment details found", null));
        }
        return ResponseEntity.ok(new ApiResponseDTO(200, "Employment details retrieved successfully", detailDto));
    }
}
