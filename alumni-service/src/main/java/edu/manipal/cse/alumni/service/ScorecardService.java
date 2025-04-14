package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.FileDto;
import edu.manipal.cse.alumni.dto.ScorecardResponseDto;
import java.util.List;

public interface ScorecardService {
    ScorecardResponseDto uploadScorecard(FileDto fileDto) throws Exception;
    List<ScorecardResponseDto> getAllScorecard(String Id);
    ScorecardResponseDto deleteScorecard(Long id);
}
