package edu.manipal.cse.lor.controller;


import edu.manipal.cse.lor.dto.UploadRequestDto;
import edu.manipal.cse.lor.repository.LorAttachmentRepository;
import edu.manipal.cse.lor.service.LorAttachmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/lor")
@Tag(name = "LoR Attachment", description = "Endpoints for uploading and managing LoR-related documents")
public class LorAttachmentController {
    @Autowired
    private LorAttachmentService lorAttachmentService;
    @Operation(summary = "Upload LoR documents", description = "Uploads supporting documents for a LoR request.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Documents uploaded successfully"),
    @ApiResponse(responseCode = "400", description = "Validation or upload error")
})
@PostMapping(value="/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ResponseEntity<?> uploadDoc(@Valid @ModelAttribute  UploadRequestDto requestDto, BindingResult result){
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors());
        }
        try {
            lorAttachmentService.uploadDocuments(requestDto);
            return ResponseEntity.ok("Documents uploaded successfully");

        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

}
