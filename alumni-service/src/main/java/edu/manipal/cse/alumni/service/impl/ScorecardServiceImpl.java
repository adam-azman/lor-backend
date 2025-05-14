package edu.manipal.cse.alumni.service.impl;

import edu.manipal.cse.alumni.dto.ScorecardDTO;
import edu.manipal.cse.alumni.dto.ScorecardResponseDTO;
import edu.manipal.cse.alumni.entity.Scorecard;
import edu.manipal.cse.alumni.exception.FileExtensionException;
import edu.manipal.cse.alumni.exception.ResourceNotFoundException;
import edu.manipal.cse.alumni.repository.ScorecardRepository;
import edu.manipal.cse.alumni.service.ScorecardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.io.FilenameUtils;
import java.io.File;
import edu.manipal.cse.alumni.exception.FileStorageException;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ScorecardServiceImpl implements ScorecardService {
    @Autowired
    private ScorecardRepository scorecardRepository;

    @Value("${file.upload.base-path}")
    private String basePath;

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("pdf", "jpeg", "png", "jpg");
    private static final long MAX_FILE_SIZE = 5000 * 1024;
    @Override
    public ScorecardResponseDTO uploadScorecard(ScorecardDTO scorecardDto) {
        String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        Path uploadDir = Path.of(basePath, datePath);
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException e) {
            throw new FileStorageException("Failed to create upload directory: " + uploadDir, e);
        }
        File uploadDirFile = uploadDir.toFile();
        if (!uploadDirFile.canWrite()) {
            throw new FileStorageException("No Write permission for directory " + uploadDir);
        }
        String Id = scorecardDto.getRegistrationId();
        int count = scorecardRepository.countByRegistrationId(Id);
        String title = scorecardDto.getTitle();
//        title=title.replaceAll("[^a-zA-Z0-9.-]", "_");
        MultipartFile file = scorecardDto.getFile();

        String filename = file.getOriginalFilename();
        String extension = "";
        if (filename != null && filename.contains(".")) {
            extension = filename.substring(filename.lastIndexOf('.') + 1).toLowerCase();
        }
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new FileExtensionException("Only PDF, JPEG, PNG, JPG files are allowed.");
        }

        // 2. Validate size
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new MaxUploadSizeExceededException(MAX_FILE_SIZE);
        }
        String fileName = String.format("%s-%04d%s", Id, ++count, getFileExtension(file));
        Path targetLocation = uploadDir.resolve(fileName);

        try {
            file.transferTo(targetLocation.toFile());
        } catch (IOException e) {
            throw new FileStorageException("Failed to save uploaded file: " + targetLocation, e);
        }
        Scorecard scorecard = Scorecard.builder()
                .title(title)
                .scorecardType(scorecardDto.getScorecardType())
                .filePath(targetLocation.toString())
                .registrationId(Id)
                .requestDate(LocalDate.now())
                .build();
        scorecardRepository.save(scorecard);
        return ScorecardResponseDTO.builder()
                .id(scorecard.getId())
                .filePath(scorecard.getFilePath())
                .title(scorecard.getTitle())
                .scorecardType(scorecard.getScorecardType())
                .requestDate(scorecard.getRequestDate())
                .registrationId(scorecard.getRegistrationId()).build();
    }

    @Override
    public List<ScorecardResponseDTO> getAllScorecard(String Id) {
        List<Scorecard> scorecards=scorecardRepository.findByRegistrationId(Id);
        return scorecards.stream()
                .map(scorecard -> ScorecardResponseDTO.builder()
                        .id(scorecard.getId())
                        .registrationId(scorecard.getRegistrationId())
                        .title(scorecard.getTitle())
                        .scorecardType(scorecard.getScorecardType())
                        .requestDate(scorecard.getRequestDate())
                        .filePath(scorecard.getFilePath())
                        .build()).collect(Collectors.toList());
    }

    @Override
    public ScorecardResponseDTO deleteScorecard(Long id) {
        Scorecard scorecard=scorecardRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Scorecard not found"));
        String filePath=scorecard.getFilePath();
        File file=new File(filePath);
        if(file.exists()){
            boolean isDeleted = file.delete();
            if (!isDeleted) {
                throw new FileStorageException("Failed to delete the file from storage.");
            }
        }else {
            throw new FileStorageException("File not found in the storage: " + filePath);
        }
        scorecardRepository.deleteById(id);

        return ScorecardResponseDTO.builder()
                .id(scorecard.getId())
                .title(scorecard.getTitle())
                .registrationId(scorecard.getRegistrationId())
                .scorecardType(scorecard.getScorecardType())
                .requestDate(scorecard.getRequestDate())
                .filePath(scorecard.getFilePath()).build();

    }

    private String getFileExtension(MultipartFile file) {
        return "." + FilenameUtils.getExtension(file.getOriginalFilename());
    }
}
