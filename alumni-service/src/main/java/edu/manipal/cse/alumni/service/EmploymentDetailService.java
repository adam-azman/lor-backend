package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.EmploymentDetailDto;

public interface EmploymentDetailService {
EmploymentDetailDto getEmploymentDetail(String id);
EmploymentDetailDto updateEmploymentDetail(EmploymentDetailDto dto);
}
