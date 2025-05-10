package edu.manipal.cse.alumni.service;

import edu.manipal.cse.alumni.dto.EmploymentDetailDTO;

public interface EmploymentDetailService {
EmploymentDetailDTO getEmploymentDetail(String id);
EmploymentDetailDTO updateEmploymentDetail(EmploymentDetailDTO dto);
}
