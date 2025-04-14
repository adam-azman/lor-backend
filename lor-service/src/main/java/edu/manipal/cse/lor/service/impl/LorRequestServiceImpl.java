package edu.manipal.cse.lor.service.impl;

import edu.manipal.cse.lor.dto.*;
import edu.manipal.cse.lor.entity.LorRequest;
import edu.manipal.cse.lor.repository.LorRequestRepository;
import edu.manipal.cse.lor.service.LorRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class LorRequestServiceImpl implements LorRequestService {

    public final LorRequestRepository lorRequestRepository;
    @Override
    public LorResponseDto submitLorRequest(LorRequestDto requestDto){

        int id=getNextRequestId();
        LorRequest lorRequest = LorRequest.builder()
                .requestId(id)
                .registrationId(requestDto.getRegistrationId())
                .facultyId(requestDto.getFacultyId())
                .requestDate(LocalDate.now())
                .status("Pending").build();
        lorRequestRepository.save(lorRequest);
        return LorResponseDto.builder()
                .requestId(lorRequest.getRequestId())
                .registrationId(lorRequest.getRegistrationId())
                .status(lorRequest.getStatus())
                .facultyId(lorRequest.getFacultyId())
                .requestDate(lorRequest.getRequestDate())
                .build();
    }
    @Override
    public FetchLorResponseDto fetchLorRequest(FetchLorRequestDto requestDto,int page,int size){
        Page<LorRequest> lorRequestsPage=lorRequestRepository.findByRegistrationId(requestDto.getRegistrationId(), PageRequest.of(page,size));

        List<LorResponseDto> lorRequests=lorRequestsPage.getContent().stream()
                .map(lor->LorResponseDto.builder()
                        .requestId(lor.getRequestId())
                        .registrationId(lor.getRegistrationId())
                        .status(lor.getStatus())
                        .facultyId(lor.getFacultyId())
                        .requestDate(lor.getRequestDate())
                        .build()).collect(Collectors.toList());
        PaginationDto paginationDto= PaginationDto.builder()
                .total(lorRequestsPage.getTotalElements())
                .per_page(size)
                .current_page(page+1)
                .total(lorRequestsPage.getTotalPages()).build();

        return FetchLorResponseDto.builder()
                .data(lorRequests)
                .pagination(paginationDto).build();
    }

    @Override
    public LorResponseDto deleteLorRequest(int id) {
        Optional<LorRequest> lorRequestOptional= lorRequestRepository.findById(id);
        if(lorRequestOptional.isEmpty()){
            return null;
        }
        LorRequest lorRequest=lorRequestOptional.get();
        lorRequestRepository.deleteById(id);

        return LorResponseDto.builder()
                .requestId(lorRequest.getRequestId())
                .registrationId(lorRequest.getRegistrationId())
                .status(lorRequest.getStatus())
                .facultyId(lorRequest.getFacultyId())
                .requestDate(lorRequest.getRequestDate())
                .build();
    }

    @Override
    public LorResponseDto updateRequestStatus(int requestID, String status) {
        Optional<LorRequest> optionalLor=lorRequestRepository.findById(requestID);
        if(optionalLor.isEmpty()){
            return null;
        }
        LorRequest lorRequest=optionalLor.get();
        if (!status.equalsIgnoreCase("Accepted") && !status.equalsIgnoreCase("Rejected")) {
            throw new IllegalArgumentException("Status must be either 'Accepted' or 'Rejected'");
        }
        lorRequest.setStatus(status);
        lorRequestRepository.save(lorRequest);
        return LorResponseDto.builder()
                .requestId(lorRequest.getRequestId())
                .registrationId(lorRequest.getRegistrationId())
                .status(lorRequest.getStatus())
                .facultyId(lorRequest.getFacultyId())
                .requestDate(lorRequest.getRequestDate())
                .build();
    }

    private int getNextRequestId(){
        Optional<LorRequest> last=lorRequestRepository.findTopByOrderByRequestIdDesc();
        return last.map(lor->lor.getRequestId()+1).orElse(1001);
    }
}
