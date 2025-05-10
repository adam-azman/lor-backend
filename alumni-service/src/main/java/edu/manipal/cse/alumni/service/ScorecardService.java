package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.ScorecardDTO;
import edu.manipal.cse.alumni.dto.ScorecardResponseDTO;
import java.util.List;

public interface ScorecardService {
    ScorecardResponseDTO uploadScorecard(ScorecardDTO scorecardDto) throws Exception;
    List<ScorecardResponseDTO> getAllScorecard(String Id);
    ScorecardResponseDTO deleteScorecard(Long id);
}
