package edu.manipal.cse.lor.service.impl;


import edu.manipal.cse.lor.dto.FileDto;
import edu.manipal.cse.lor.dto.UploadRequestDto;
import edu.manipal.cse.lor.entity.LorAttachment;
import edu.manipal.cse.lor.repository.LorAttachmentRepository;
import edu.manipal.cse.lor.service.LorAttachmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FilenameUtils;

@Service
public class LorAttachmentServiceImpl implements LorAttachmentService {
    @Autowired
    private LorAttachmentRepository lorAttachmentRepository;

    @Value("${file.upload.base-path}")
    private String basePath;

    @Override
    public void uploadDocuments(UploadRequestDto requestDto) throws Exception{

        String datePath =new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String uploadDir =basePath+ File.separator +datePath;
        Files.createDirectories(Paths.get(uploadDir));
        String id=requestDto.getRegistrationId();
        File uploadDirFile = new File(uploadDir);

        if (!uploadDirFile.canWrite()) {
            throw new IOException("No write permission for directory: " + uploadDir);
        }

        int count =lorAttachmentRepository.countByRegistrationId(id);
        for (FileDto fileDto:requestDto.getData()){
            String title=fileDto.getTitle();
            title = title.replaceAll("[^a-zA-Z0-9.-]", "_");
            MultipartFile file= fileDto.getFile();
//            String originalFilename = file.getOriginalFilename();
//            originalFilename = originalFilename.replaceAll("[^a-zA-Z0-9.-]", "_");
            String fileName=String.format("%s-%s-%04d%s", id, title, ++count, getFileExtension(file));
            String filePath =uploadDir+File.separator +fileName;
            file.transferTo(new File(filePath));
            LorAttachment attachment =new LorAttachment();
            attachment.setRegistrationId(id);
            attachment.setTitle(title);
            attachment.setFilePath(filePath);
            lorAttachmentRepository.save(attachment);
            
        }

    }
    private String getFileExtension(MultipartFile file) {
        return "." + FilenameUtils.getExtension(file.getOriginalFilename());
    }


}
