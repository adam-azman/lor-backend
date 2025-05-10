package edu.manipal.cse.alumni.service.impl;

import edu.manipal.cse.alumni.dto.*;
import edu.manipal.cse.alumni.entity.Alumni;
import edu.manipal.cse.alumni.exception.BadRequestException;
import edu.manipal.cse.alumni.exception.ResourceNotFoundException;
import edu.manipal.cse.alumni.repository.AlumniRepository;
import edu.manipal.cse.alumni.service.AlumniService;
import edu.manipal.cse.alumni.service.EmploymentDetailService;
import edu.manipal.cse.alumni.service.ScorecardService;
import edu.manipal.cse.alumni.service.UniversityService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

@Service
public class AlumniServiceImpl implements AlumniService {

    private final EmploymentDetailService employmentDetailService;
    private final ScorecardService scorecardService;
    private final UniversityService universityService;
    private final AlumniRepository alumniRepository;

    public AlumniServiceImpl(EmploymentDetailService employmentDetailService,
                             ScorecardService scorecardService,
                             UniversityService universityService,
                             AlumniRepository alumniRepository) {
        this.employmentDetailService = employmentDetailService;
        this.scorecardService = scorecardService;
        this.universityService = universityService;
        this.alumniRepository = alumniRepository;
    }

    @Override
    public AlumniResponseDTO findAlumniByRegistrationIdAndDateOfBirth(AlumniRequestDTO requestDto) {


        LocalDate dob;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dob = LocalDate.parse(requestDto.getDateOfBirth(), formatter);
        } catch (DateTimeParseException e) {
            throw new BadRequestException("Invalid date format");
        }


        Optional<Alumni> alumniOptional = alumniRepository.findByRegistrationIdAndDateOfBirth(
                requestDto.getRegistrationId(),
                dob
        );


        Alumni alumni = alumniOptional.orElseThrow(() -> new ResourceNotFoundException("No records found"));

        return AlumniResponseDTO.builder()
                .registrationId(alumni.getRegistrationId())
                .dateOfBirth(alumni.getDateOfBirth().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .firstName(alumni.getFirstName())
                .lastName(alumni.getLastName())
                .learnerMailAddress(alumni.getLearnerMailAddress())
                .personalMail(alumni.getPersonalMail())
                .mobileNumber(alumni.getMobileNumber())
                .status(alumni.getStatus())
//                .isEmployed(alumni.getIsEmployed())
                .build();
    }

    @Override
    public AlumniResponseDTO GetAlumniByRegistrationId(String id) {
        Optional<Alumni> alumniOptional = alumniRepository.findByRegistrationId(id);


        Alumni alumni = alumniOptional.orElseThrow(() -> new ResourceNotFoundException("No records found"));

        return AlumniResponseDTO.builder()
                .registrationId(alumni.getRegistrationId())
                .dateOfBirth(alumni.getDateOfBirth().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .firstName(alumni.getFirstName())
                .lastName(alumni.getLastName())
                .learnerMailAddress(alumni.getLearnerMailAddress())
                .personalMail(alumni.getPersonalMail())
                .mobileNumber(alumni.getMobileNumber())
                .status(alumni.getStatus())
//                .isEmployed(alumni.getIsEmployed())
                .build();
    }

    @Override
    public UpdateResponseDTO updateAlumniDetails(AlumniUpdateRequestDTO alumniUpdateRequestDto){
        Optional<Alumni> alumniOptional = alumniRepository.findByRegistrationId(alumniUpdateRequestDto.getRegistrationId());
        Alumni alumni =alumniOptional.orElseThrow(()-> new ResourceNotFoundException("No record found"));

        alumni.setPersonalMail(alumniUpdateRequestDto.getPersonalMail());
        alumni.setMobileNumber(alumniUpdateRequestDto.getMobileNumber());
        alumni.setStatus("Updated");

        alumniRepository.save(alumni);


        return UpdateResponseDTO.builder().
                registrationId(alumni.getRegistrationId())
                .personalMail(alumni.getPersonalMail())
                .mobileNumber(alumni.getMobileNumber())
                .status(alumni.getStatus()).build();
    }
    @Override
    public FullAlumniDetailDTO fetchFullDetail(String registrationId) {
        AlumniResponseDTO alumni = GetAlumniByRegistrationId(registrationId);
        EmploymentDetailDTO employment = employmentDetailService.getEmploymentDetail(registrationId);
        List<ScorecardResponseDTO> scorecards = scorecardService.getAllScorecard(registrationId);
        List<UniversityResponseDTO> universities = universityService.getUniversitiesByRegistrationId(registrationId);

        return FullAlumniDetailDTO.builder()
                .alumni(alumni)
                .employment(employment)
                .scorecards(scorecards)
                .universities(universities)
                .build();
    }
}
