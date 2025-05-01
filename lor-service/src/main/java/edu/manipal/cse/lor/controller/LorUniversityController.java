package edu.manipal.cse.lor.controller;

import edu.manipal.cse.lor.dto.ApiResponseDto;
import edu.manipal.cse.lor.dto.UniBulkRequestDto;
import edu.manipal.cse.lor.dto.UniResponseDto;
import edu.manipal.cse.lor.service.LorUniversityService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/lor/")
@Validated
@Tag(name = "LoR University", description = "Endpoints for submitting LoR university/program info")
public class LorUniversityController {
    public final LorUniversityService lorUniversityService;
    public LorUniversityController(LorUniversityService lorUniversityService){
        this.lorUniversityService=lorUniversityService;
    }
    @Operation(summary = "Submit university/program info", description = "Submits a batch of university/program information for LoR requests.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Added Universities & Program names successfully")
})
@PostMapping("submit-uni-req")
public ResponseEntity<?> submitUniRequest(@Valid @RequestBody UniBulkRequestDto requests){
        UniResponseDto response=lorUniversityService.submitUniversity(requests);
        return ResponseEntity.ok(new ApiResponseDto(200,"Added Universities & Program names successfully",response.getData()));
    }


}
