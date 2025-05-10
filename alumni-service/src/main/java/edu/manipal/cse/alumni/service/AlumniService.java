package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.*;

public interface AlumniService {
    AlumniResponseDto findAlumniByRegistrationIdAndDateOfBirth(AlumniRequestDto requestDto);
    AlumniResponseDto GetAlumniByRegistrationId(String id);
    UpdateResponseDto updateAlumniDetails(AlumniUpdateRequestDto updateRequestDto);
    FullAlumniDetailDto fetchFullDetail(String registrationId);
}
