package edu.manipal.cse.lor.controller;

import edu.manipal.cse.lor.dto.*;
import edu.manipal.cse.lor.exception.InternalServerErrorException;
import edu.manipal.cse.lor.service.LorRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/lor/request/")
@Validated
@Tag(name = "LoR Request", description = "Endpoints for managing LoR requests")
public class LorRequestController {

    public final LorRequestService lorRequestService;

    public LorRequestController(LorRequestService lorRequestService){
        this.lorRequestService=lorRequestService;
    }

    @Operation(summary = "Submit LoR request", description = "Submits a new Letter of Recommendation (LoR) request.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Added LoR request successfully")
})
@PostMapping("submit")
public ResponseEntity<?> submitRequest(@Valid @RequestBody LorRequestDto lorRequestDto){
            LorResponseDto responseDto = lorRequestService.submitLorRequest(lorRequestDto);
            return ResponseEntity.ok(new ApiResponseDto(200,"Added LoR request successfully",responseDto));

    }

    @Operation(summary = "Fetch LoR requests", description = "Fetches LoR requests for an alumni with pagination.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Fetched LoR requests list successfully")
})
@GetMapping("fetch/{registrationId}")
public ResponseEntity<?> fetchLorRequests(@PathVariable String registrationId){
//            FetchLorResponseDto fetchResponse=lorRequestService.fetchLorRequest(requestDto,1,100);
        List<LorResponseDto> lorList = lorRequestService.fetchLorRequest(registrationId);

        return ResponseEntity.ok(new ApiResponseDto(200, "Fetched LoR requests list successfully", lorList));

    }
    @Operation(summary = "Delete LoR request", description = "Deletes a LoR request by its ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Deleted LoR request successfully"),
    @ApiResponse(responseCode = "404", description = "LoR request not found")
})
@DeleteMapping("delete/{id}")
public ResponseEntity<?> deleteLorRequest(@PathVariable String id){
        LorResponseDto responseDto=lorRequestService.deleteLorRequest(id);
        if (responseDto==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponseDto(404, "LoR request not found", null));

        }
        return ResponseEntity.ok(new ApiResponseDto(200, "Deleted LoR request successfully", responseDto));
    }


//    @Operation(summary = "Update LoR request status", description = "Updates the status of a LoR request (Accepted/Rejected). Only accessible by faculty.")
//@ApiResponses(value = {
//    @ApiResponse(responseCode = "200", description = "Updated LoR request status successfully"),
//    @ApiResponse(responseCode = "400", description = "Invalid status value"),
//    @ApiResponse(responseCode = "404", description = "LoR request not found")
//})
//@PutMapping("update-status")
//    public ResponseEntity<?> updateLorStatus(@Valid @RequestBody LorStatusUpdateDto statusDto) {
//        try {
//            LorResponseDto updated = lorRequestService.updateRequestStatus(statusDto.getRequestId(), statusDto.getStatus());
//            if (updated == null) {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        .body(new ErrorResponseDto(404, "LoR request not found", null));
//            }
//            return ResponseEntity.ok(new ApiResponseDto(200, "Updated LoR request status successfully", updated));
//        } catch (IllegalArgumentException ex) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(new ErrorResponseDto(400, ex.getMessage(), null));
//        }
//    }


    @Operation(summary = "Get LoR requests by faculty", description = "Fetches all LoR requests assigned to a specific faculty.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Fetched requests successfully")
    })
    @GetMapping("faculty-requests/{facultyId}")
    public ResponseEntity<?> getRequestsByFaculty(@PathVariable String facultyId) {
        List<LorResponseDto> response = lorRequestService.getRequestsByFaculty(facultyId);
        return ResponseEntity.ok(new ApiResponseDto(200, "Fetched requests successfully", response));
    }
    @Operation(summary = "Get all LoR requests", description = "Fetches all LoR requests (Admin use).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Fetched all requests successfully")
    })
    @GetMapping("admin/all")
    public ResponseEntity<?> getAllRequests() {
        List<LorResponseDto> response = lorRequestService.getAllRequests();
        return ResponseEntity.ok(new ApiResponseDto(200, "Fetched all requests successfully", response));
    }
    @GetMapping("fetch-request/{requestId}")
    public ResponseEntity<?> fetchLorRequestsByRequestId(@PathVariable String requestId){
//            FetchLorResponseDto fetchResponse=lorRequestService.fetchLorRequest(requestDto,1,100);
        LorResponseDto lorList = lorRequestService.fetchLorRequestByRequestId(requestId);

        return ResponseEntity.ok(new ApiResponseDto(200, "Fetched LoR requests list successfully", lorList));

    }
    @PutMapping("/accept")
    public ResponseEntity<?> acceptLor(@RequestBody AcceptLorDto dto) {
        LorResponseDto response = lorRequestService.acceptLor(dto);
        if (response == null) {
            return ResponseEntity.status(404).body("Request ID not found");
        }
        return ResponseEntity.ok(new ApiResponseDto(200, "LoR accepted successfully", response));
    }

    @PutMapping("/reject")
    public ResponseEntity<?> rejectLor(@RequestBody RejectLorDto dto) {
        LorResponseDto response = lorRequestService.rejectLor(dto);
        if (response == null) {
            return ResponseEntity.status(404).body("Request ID not found");
        }
        return ResponseEntity.ok(new ApiResponseDto(200, "LoR rejected", response));
    }



}
