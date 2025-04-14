package edu.manipal.cse.lor.service;

import edu.manipal.cse.lor.dto.UploadRequestDto;
import edu.manipal.cse.lor.entity.LorAttachment;

import java.util.List;
public interface LorAttachmentService {
    void uploadDocuments(UploadRequestDto requestDto) throws Exception;
//    List<LorAttachment> listAllDocuments();
//    void deleteDocuments(Long id) throws Exception;
}
