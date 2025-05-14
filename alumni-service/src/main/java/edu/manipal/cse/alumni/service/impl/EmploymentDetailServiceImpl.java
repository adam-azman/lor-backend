package edu.manipal.cse.alumni.service.impl;

import edu.manipal.cse.alumni.dto.EmploymentDetailDTO;
import edu.manipal.cse.alumni.entity.EmploymentDetail;
import edu.manipal.cse.alumni.exception.ResourceNotFoundException;
import edu.manipal.cse.alumni.repository.EmploymentDetailsRepository;
import edu.manipal.cse.alumni.service.EmploymentDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmploymentDetailServiceImpl implements EmploymentDetailService {
    @Autowired
    private EmploymentDetailsRepository employmentDetailsRepository;
    @Override
    public EmploymentDetailDTO getEmploymentDetail(String id) {
        Optional<EmploymentDetail> employmentDetailOptional=employmentDetailsRepository.findByRegistrationId(id);
        if (employmentDetailOptional.isEmpty()){
            throw new ResourceNotFoundException("Employement detail not fould");
        }
        EmploymentDetail employmentDetail=employmentDetailOptional.get();
        return EmploymentDetailDTO.builder()
                .employmentStatus(employmentDetail.getEmploymentStatus())
                .workDetails(employmentDetail.getWorkDetails())
                .companyName(employmentDetail.getCompanyName())
                .registrationId(employmentDetail.getRegistrationId())
                .workIndustry(employmentDetail.getWorkIndustry())
                .workTitle(employmentDetail.getWorkTitle()).build();

    }

    @Override
    public EmploymentDetailDTO updateEmploymentDetail(EmploymentDetailDTO dto) {
        Optional<EmploymentDetail> employmentDetailOptional=employmentDetailsRepository.findByRegistrationId(dto.getRegistrationId());
        EmploymentDetail employmentDetail=employmentDetailOptional.orElseGet(EmploymentDetail::new);
        employmentDetail.setRegistrationId(dto.getRegistrationId());
        employmentDetail.setEmploymentStatus(dto.getEmploymentStatus());
        if("employed".equalsIgnoreCase(dto.getEmploymentStatus())){
            employmentDetail.setCompanyName(dto.getCompanyName());
            employmentDetail.setWorkIndustry(dto.getWorkIndustry());
            employmentDetail.setWorkTitle(dto.getWorkTitle());
            employmentDetail.setWorkDetails(null);
        }else if ("self-employed".equalsIgnoreCase(dto.getEmploymentStatus())){
            employmentDetail.setCompanyName(null);
            employmentDetail.setWorkIndustry(null);
            employmentDetail.setWorkTitle(null);
            employmentDetail.setWorkDetails(dto.getWorkDetails());
        }else{
            throw new IllegalArgumentException("Invalid employment status");
        }
        employmentDetail=employmentDetailsRepository.save(employmentDetail);

        return EmploymentDetailDTO.builder()
                .employmentStatus(employmentDetail.getEmploymentStatus())
                .workDetails(employmentDetail.getWorkDetails())
                .companyName(employmentDetail.getCompanyName())
                .registrationId(employmentDetail.getRegistrationId())
                .workIndustry(employmentDetail.getWorkIndustry())
                .workTitle(employmentDetail.getWorkTitle()).build();
    }
}
