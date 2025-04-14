package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.controller.UniversityController;
import edu.manipal.cse.alumni.dto.ApiResponseDto;
import edu.manipal.cse.alumni.dto.UniRequestDto;
import edu.manipal.cse.alumni.dto.UniResponseDto;

import java.util.List;

public interface UniversityService {
    UniResponseDto sumbitUniversity(UniRequestDto uniRequestDto);
    List<UniResponseDto> getUniversitiesByRegistrationId(String id);
    UniResponseDto deleteUniversity(Long id);
}
