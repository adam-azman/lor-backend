package edu.manipal.cse.alumni.controller;


import edu.manipal.cse.alumni.dto.ApiResponseDto;
import edu.manipal.cse.alumni.dto.ErrorResponseDto;
import edu.manipal.cse.alumni.dto.FileDto;
import edu.manipal.cse.alumni.dto.ScorecardResponseDto;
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

@RestController
@RequestMapping("/api/v1/alumni")
@Validated
public class ScorecardController {
    @Autowired
    private ScorecardService scorecardService;

    @PostMapping(value="/submit-scorecard", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> submitScorecard(@Valid @ModelAttribute FileDto fileDto, BindingResult result){
        if (result.hasErrors()){
            return ResponseEntity.badRequest().body(
                    new ErrorResponseDto(400,"An Error has occurred",result.getAllErrors())
            );
        }
        try{
            ScorecardResponseDto responseDto=scorecardService.uploadScorecard(fileDto);
            return ResponseEntity.ok(new ApiResponseDto(200, "Scorecard uploaded Successfully", responseDto));
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ErrorResponseDto(500, "Document upload failed", e.getMessage())
            );
        }


    }
    @GetMapping("scorecards/{id}")
    public  ResponseEntity<?> getAllScorecards(@PathVariable String id){
        List<ScorecardResponseDto> scorecards=scorecardService.getAllScorecard(id);
        return ResponseEntity.ok(new ApiResponseDto(200, "Scorecards retrieved successfully", scorecards));
    }
    @DeleteMapping("scorecard/{id}")
    public ResponseEntity<?> deleteScorecard(@PathVariable Long id){
        try{
            ScorecardResponseDto deleted=scorecardService.deleteScorecard(id);
            return ResponseEntity.ok(new ApiResponseDto(200, "Scorecard deleted successfully", deleted));

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ErrorResponseDto(404, "Scorecard not found", e.getMessage()));
        }
    }
}
