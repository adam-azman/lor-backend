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

@RestController
@RequestMapping("/api/v1/lor")
public class LorAttachmentController {
    @Autowired
    private LorAttachmentService lorAttachmentService;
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
