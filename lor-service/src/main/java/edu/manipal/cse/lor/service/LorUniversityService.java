package edu.manipal.cse.lor.service;

import edu.manipal.cse.lor.dto.UniBulkRequestDto;
import edu.manipal.cse.lor.dto.UniResponseDto;

public interface LorUniversityService {
    UniResponseDto submitUniversity(UniBulkRequestDto bulkRequestDto);
}
