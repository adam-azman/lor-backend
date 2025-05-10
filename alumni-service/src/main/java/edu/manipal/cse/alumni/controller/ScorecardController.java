package edu.manipal.cse.alumni.controller;


import edu.manipal.cse.alumni.dto.ApiResponseDTO;
import edu.manipal.cse.alumni.dto.ErrorResponseDTO;
import edu.manipal.cse.alumni.dto.ScorecardDTO;
import edu.manipal.cse.alumni.dto.ScorecardResponseDTO;
import edu.manipal.cse.alumni.service.ScorecardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/alumni/scorecard")
@Validated
@Tag(name = "Scorecard", description = "Endpoints for managing alumni scorecards")
public class ScorecardController {
    @Autowired
    private ScorecardService scorecardService;

    @Operation(summary = "Submit a scorecard", description = "Uploads a scorecard document for an alumni.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Scorecard uploaded successfully"),
    @ApiResponse(responseCode = "400", description = "Validation error"),
    @ApiResponse(responseCode = "500", description = "Document upload failed")
})
@PostMapping(value="/submit", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ResponseEntity<?> submitScorecard(@Valid @ModelAttribute ScorecardDTO scorecardDto, BindingResult result){
//        if (result.hasErrors()){
//            return ResponseEntity.badRequest().body(
//                    new ErrorResponseDTO(400,"An Error has occurred",result.getAllErrors())
//            );
//        }
//        try{
            ScorecardResponseDTO responseDto=scorecardService.uploadScorecard(scorecardDto);
            return ResponseEntity.ok(new ApiResponseDTO(200, "Scorecard uploaded Successfully", responseDto));
//        }
//        catch (Exception e){
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
//                    new ErrorResponseDTO(500, "Document upload failed", e.getMessage())
//            );
//        }


    }
    @Operation(summary = "Get all scorecards", description = "Fetches all scorecards for a given alumni registration ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Scorecards retrieved successfully")
})
@GetMapping("/fetch/{reg_id}")
public  ResponseEntity<?> getAllScorecards(@PathVariable String reg_id){
        List<ScorecardResponseDTO> scorecards=scorecardService.getAllScorecard(reg_id);
        return ResponseEntity.ok(new ApiResponseDTO(200, "Scorecards retrieved successfully", scorecards));
    }
    @Operation(summary = "Delete a scorecard", description = "Deletes a scorecard by its ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Scorecard deleted successfully"),
    @ApiResponse(responseCode = "404", description = "Scorecard not found")
})
@DeleteMapping("/delete/{id}")
public ResponseEntity<?> deleteScorecard(@PathVariable Long id){
//        try{
            ScorecardResponseDTO deleted=scorecardService.deleteScorecard(id);
            return ResponseEntity.ok(new ApiResponseDTO(200, "Scorecard deleted successfully", deleted));

//        }catch (Exception e){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
//                    new ErrorResponseDTO(404, "Scorecard not found", e.getMessage()));
//        }
    }
}
