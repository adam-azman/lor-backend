package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.*;

public interface AlumniService {
    AlumniResponseDTO findAlumniByRegistrationIdAndDateOfBirth(AlumniRequestDTO requestDto);
    AlumniResponseDTO GetAlumniByRegistrationId(String id);
    UpdateResponseDTO updateAlumniDetails(AlumniUpdateRequestDTO updateRequestDto);
    FullAlumniDetailDTO fetchFullDetail(String registrationId);
}
