package edu.manipal.cse.lor.service.impl;


import edu.manipal.cse.lor.dto.UniBulkRequestDto;
import edu.manipal.cse.lor.dto.UniResponseDto;
import edu.manipal.cse.lor.entity.LorUniversity;
import edu.manipal.cse.lor.repository.LorUniversityRepository;
import edu.manipal.cse.lor.service.LorRequestService;
import edu.manipal.cse.lor.service.LorUniversityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LorUniversityServiceImpl implements LorUniversityService {
    private final LorUniversityRepository lorUniversityRepository;

    @Override
    public UniResponseDto submitUniversity(UniBulkRequestDto requests){
        List<LorUniversity> universities=requests.getData().stream().map(dto->{
            LorUniversity entity = new LorUniversity();
            entity.setRegistrationId(dto.getRegistrationId());
            entity.setUniversityId(dto.getUniversityId());
            entity.setProgramName(dto.getProgramName());
            return entity;

        }).collect(Collectors.toList());
        lorUniversityRepository.saveAll(universities);
        return UniResponseDto.builder().data(requests.getData()).build();
    }

}
