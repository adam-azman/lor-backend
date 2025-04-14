package edu.manipal.cse.alumni.service.impl;

import edu.manipal.cse.alumni.dto.FileDto;
import edu.manipal.cse.alumni.dto.ScorecardResponseDto;
import edu.manipal.cse.alumni.entity.Scorecard;
import edu.manipal.cse.alumni.repository.ScorecardRepository;
import edu.manipal.cse.alumni.service.ScorecardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.commons.io.FilenameUtils;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScorecardServiceImpl implements ScorecardService {
    @Autowired
    private ScorecardRepository scorecardRepository;

    @Value("${file.upload.base-path}")
    private String basePath;

    @Override
    public ScorecardResponseDto uploadScorecard(FileDto fileDto) throws Exception{
        String datePath = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String uploadDir=basePath+ File.separator+datePath;
        Files.createDirectories(Path.of(uploadDir));
        File uploadDirFile=new File(uploadDir);
        if(!uploadDirFile.canWrite()){
            throw new IOException("No Write permission for directory"+uploadDir);
        }
        String Id= fileDto.getRegistrationId();
        int count=scorecardRepository.countByRegistrationId(Id);
        String title= fileDto.getTitle();
        title=title.replaceAll("[^a-zA-Z0-9.-]", "_");
        MultipartFile file= fileDto.getFile();
        String fileName=String.format("%s-%s-%04d%s", Id, title, ++count, getFileExtension(file));
        String filePath =uploadDir+File.separator +fileName;
        file.transferTo(new File(filePath));
        Scorecard scorecard=Scorecard.builder()
                .title(title)
                .filePath(filePath)
                .registrationId(Id)
                .build();
        scorecardRepository.save(scorecard);
        return ScorecardResponseDto.builder()
                .id(scorecard.getId())
                .filePath(scorecard.getFilePath())
                .title(scorecard.getTitle())
                .registrationId(scorecard.getRegistrationId()).build();
    }

    @Override
    public List<ScorecardResponseDto> getAllScorecard(String Id) {
        List<Scorecard> scorecards=scorecardRepository.findByRegistrationId(Id);
        return scorecards.stream()
                .map(scorecard -> ScorecardResponseDto.builder()
                        .id(scorecard.getId())
                        .registrationId(scorecard.getRegistrationId())
                        .title(scorecard.getTitle())
                        .filePath(scorecard.getFilePath())
                        .build()).collect(Collectors.toList());
    }

    @Override
    public ScorecardResponseDto deleteScorecard(Long id) {
        Scorecard scorecard=scorecardRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Scorecard not found"));
        String filePath=scorecard.getFilePath();
        File file=new File(filePath);
        if(file.exists()){
            boolean isDeleted = file.delete();
            if (!isDeleted) {
                throw new RuntimeException("Failed to delete the file from storage.");
            }
        }else {
            throw new RuntimeException("File not found in the storage: " + filePath);
        }
        scorecardRepository.deleteById(id);

        return ScorecardResponseDto.builder()
                .id(scorecard.getId())
                .title(scorecard.getTitle())
                .registrationId(scorecard.getRegistrationId())
                .filePath(scorecard.getFilePath()).build();

    }

    private String getFileExtension(MultipartFile file) {
        return "." + FilenameUtils.getExtension(file.getOriginalFilename());
    }
}
