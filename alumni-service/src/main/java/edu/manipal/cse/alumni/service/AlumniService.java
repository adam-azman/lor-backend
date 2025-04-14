package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.AlumniResponseDto;
import edu.manipal.cse.alumni.dto.AlumniRequestDto;
import edu.manipal.cse.alumni.dto.AlumniUpdateRequestDto;
import edu.manipal.cse.alumni.dto.UpdateResponseDto;

public interface AlumniService {
    AlumniResponseDto findAlumniByRegistrationIdAndDateOfBirth(AlumniRequestDto requestDto);
    UpdateResponseDto updateAlumniDetails(AlumniUpdateRequestDto updateRequestDto);
}
