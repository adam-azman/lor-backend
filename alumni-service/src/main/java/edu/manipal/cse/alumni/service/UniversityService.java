package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.UniversityRequestDTO;
import edu.manipal.cse.alumni.dto.UniversityResponseDTO;

import java.util.List;

public interface UniversityService {
    UniversityResponseDTO sumbitUniversity(UniversityRequestDTO universityRequestDto);
    List<UniversityResponseDTO> getUniversitiesByRegistrationId(String id);
    UniversityResponseDTO deleteUniversity(Long id);
}
