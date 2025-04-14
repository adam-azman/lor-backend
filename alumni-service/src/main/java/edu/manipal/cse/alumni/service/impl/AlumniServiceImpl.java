package edu.manipal.cse.alumni.service.impl;

import edu.manipal.cse.alumni.dto.AlumniRequestDto;
import edu.manipal.cse.alumni.dto.AlumniResponseDto;
import edu.manipal.cse.alumni.dto.AlumniUpdateRequestDto;
import edu.manipal.cse.alumni.dto.UpdateResponseDto;
import edu.manipal.cse.alumni.entity.Alumni;
import edu.manipal.cse.alumni.exception.BadRequestException;
import edu.manipal.cse.alumni.exception.ResourceNotFoundException;
import edu.manipal.cse.alumni.repository.AlumniRepository;
import edu.manipal.cse.alumni.service.AlumniService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

@Service
public class AlumniServiceImpl implements AlumniService {

    private final AlumniRepository alumniRepository;

    public AlumniServiceImpl(AlumniRepository alumniRepository) {
        this.alumniRepository = alumniRepository;
    }

    @Override
    public AlumniResponseDto findAlumniByRegistrationIdAndDateOfBirth(AlumniRequestDto requestDto) {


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


        return AlumniResponseDto.builder()
                .registrationId(alumni.getRegistrationId())
                .dateOfBirth(alumni.getDateOfBirth().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .firstName(alumni.getFirstName())
                .lastName(alumni.getLastName())
                .learnerMailAddress(alumni.getLearnerMailAddress())
                .personalMail(alumni.getPersonalMail())
                .mobileNumber(alumni.getMobileNumber())
                .status(alumni.getStatus())
                .isEmployed(alumni.getIsEmployed())
                .build();
    }
    @Override
    public UpdateResponseDto updateAlumniDetails(AlumniUpdateRequestDto alumniUpdateRequestDto){
        Optional<Alumni> alumniOptional = alumniRepository.findByRegistrationId(alumniUpdateRequestDto.getRegistrationId());
        Alumni alumni =alumniOptional.orElseThrow(()-> new ResourceNotFoundException("No record found"));

        alumni.setPersonalMail(alumniUpdateRequestDto.getPersonalMail());
        alumni.setMobileNumber(alumniUpdateRequestDto.getMobileNumber());
        alumni.setStatus("Updated");

        alumniRepository.save(alumni);



        return UpdateResponseDto.builder().
                registrationId(alumni.getRegistrationId())
                .personalMail(alumni.getPersonalMail())
                .mobileNumber(alumni.getMobileNumber())
                .status(alumni.getStatus()).build();
    }
}
