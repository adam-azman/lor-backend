package edu.manipal.cse.alumni.service.impl;

import edu.manipal.cse.alumni.dto.ApiResponseDto;
import edu.manipal.cse.alumni.dto.UniRequestDto;
import edu.manipal.cse.alumni.dto.UniResponseDto;
import edu.manipal.cse.alumni.entity.University;
import edu.manipal.cse.alumni.repository.UniversityRepository;
import edu.manipal.cse.alumni.service.UniversityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UniversityServiceImpl implements UniversityService {
    private final UniversityRepository universityRepository;
    @Override
    public UniResponseDto sumbitUniversity(UniRequestDto requestDto) {
        University university=  University.builder()
                .universityId(requestDto.getUniversityId())
                .registrationId(requestDto.getRegistrationId())
                .requestDate(LocalDate.now())
                .programName(requestDto.getProgramName()).build();
        universityRepository.save(university);

        return UniResponseDto.builder()
                .id(university.getId())
                .programName(university.getProgramName())
                .universityId(university.getUniversityId())
                .requestDate(university.getRequestDate())
                .registrationId(university.getRegistrationId()).build();
    }

    @Override
    public List<UniResponseDto> getUniversitiesByRegistrationId(String id) {
        List<University> universities=universityRepository.findByRegistrationId(id);

        return universities.stream().map(university -> UniResponseDto.builder()
                .id(university.getId())
                .registrationId(university.getRegistrationId())
                .programName(university.getProgramName())
                .requestDate(university.getRequestDate())
                .universityId(university.getUniversityId()).build()).collect(Collectors.toList());
    }

    @Override
    public UniResponseDto deleteUniversity(Long id) {
        University university=universityRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("University Not found with the given Id"));
        universityRepository.delete(university);
        return UniResponseDto.builder()
                .id(university.getId())
                .programName(university.getProgramName())
                .universityId(university.getUniversityId())
                .requestDate(university.getRequestDate())
                .registrationId(university.getRegistrationId())
                .build();
    }
}
