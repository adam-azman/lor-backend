package edu.manipal.cse.lor.controller;

import edu.manipal.cse.lor.dto.*;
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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/lor/")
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
@PostMapping("submit-lor-request")
public ResponseEntity<?> submitRequest(@Valid @RequestBody LorRequestDto lorRequestDto){
            LorResponseDto responseDto = lorRequestService.submitLorRequest(lorRequestDto);
            return ResponseEntity.ok(new ApiResponseDto(200,"Added LoR request successfully",responseDto));

    }

    @Operation(summary = "Fetch LoR requests", description = "Fetches LoR requests for an alumni with pagination.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Fetched LoR requests list successfully")
})
@GetMapping("fetch-lor-req")
public ResponseEntity<?> fetchLorRequests(@Valid @RequestBody FetchLorRequestDto requestDto){
            FetchLorResponseDto fetchResponse=lorRequestService.fetchLorRequest(requestDto,1,10);
            return ResponseEntity.ok(new ApiFetchResponseDto(200,"Fetched LoR requests list successfully",fetchResponse.getData(),fetchResponse.getPagination()));

    }
    @Operation(summary = "Delete LoR request", description = "Deletes a LoR request by its ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Deleted LoR request successfully"),
    @ApiResponse(responseCode = "404", description = "LoR request not found")
})
@DeleteMapping("delete/{id}")
public ResponseEntity<?> deleteLorRequest(@PathVariable int id){
        LorResponseDto responseDto=lorRequestService.deleteLorRequest(id);
        if (responseDto==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponseDto(404, "LoR request not found", null));

        }
        return ResponseEntity.ok(new ApiResponseDto(200, "Deleted LoR request successfully", responseDto));
    }
    @Operation(summary = "Update LoR request status", description = "Updates the status of a LoR request (Accepted/Rejected). Only accessible by faculty.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Updated LoR request status successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid status value"),
    @ApiResponse(responseCode = "404", description = "LoR request not found")
})
@PutMapping("update-status")
    public ResponseEntity<?> updateLorStatus(@Valid @RequestBody LorStatusUpdateDto statusDto) {
        try {
            LorResponseDto updated = lorRequestService.updateRequestStatus(statusDto.getRequestId(), statusDto.getStatus());
            if (updated == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponseDto(404, "LoR request not found", null));
            }
            return ResponseEntity.ok(new ApiResponseDto(200, "Updated LoR request status successfully", updated));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponseDto(400, ex.getMessage(), null));
        }
    }



}
