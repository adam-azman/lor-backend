package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.ScorecardDto;
import edu.manipal.cse.alumni.dto.ScorecardResponseDto;
import java.util.List;

public interface ScorecardService {
    ScorecardResponseDto uploadScorecard(ScorecardDto scorecardDto) throws Exception;
    List<ScorecardResponseDto> getAllScorecard(String Id);
    ScorecardResponseDto deleteScorecard(Long id);
}
