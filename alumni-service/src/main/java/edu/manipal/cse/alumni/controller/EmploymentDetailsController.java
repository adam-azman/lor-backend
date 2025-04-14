package edu.manipal.cse.alumni.controller;


import edu.manipal.cse.alumni.dto.ApiResponseDto;
import edu.manipal.cse.alumni.dto.EmploymentDetailDto;
import edu.manipal.cse.alumni.service.EmploymentDetailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/alumni/employment")
public class EmploymentDetailsController {
    @Autowired
    private EmploymentDetailService employmentDetailService;
    @PostMapping("/update")
    public ResponseEntity<?> updateEmploymentDetails(@Valid @RequestBody EmploymentDetailDto detailDto){
        EmploymentDetailDto employmentDetailDto=employmentDetailService.updateEmploymentDetail(detailDto);
        return ResponseEntity.ok(new ApiResponseDto(200, "Employment Details updated successfully", employmentDetailDto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getEmploymentDetails(@PathVariable String id){
        EmploymentDetailDto detailDto=employmentDetailService.getEmploymentDetail(id);
        if (detailDto==null){
            return ResponseEntity.ok(new ApiResponseDto(200, "No employment details found", null));
        }
        return ResponseEntity.ok(new ApiResponseDto(200, "Employment details retrieved successfully", detailDto));
    }
}
