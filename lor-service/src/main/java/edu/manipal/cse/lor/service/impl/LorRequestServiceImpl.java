package edu.manipal.cse.lor.service.impl;

import edu.manipal.cse.lor.dto.*;
import edu.manipal.cse.lor.entity.LorRequest;
import edu.manipal.cse.lor.repository.LorRequestRepository;
import edu.manipal.cse.lor.service.LorRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import edu.manipal.cse.lor.exception.ResourceNotFoundException;


@Service
@RequiredArgsConstructor
public class LorRequestServiceImpl implements LorRequestService {

    public final LorRequestRepository lorRequestRepository;
    @Override
    public LorResponseDTO submitLorRequest(LorRequestDTO requestDto){

        String id=getNextRequestId(requestDto.getRegistrationId());
        LorRequest lorRequest = LorRequest.builder()
                .requestId(id)
                .registrationId(requestDto.getRegistrationId())
                .facultyId(requestDto.getFacultyId())
                .draftLor(requestDto.getDraftLor())
                .requestDate(LocalDate.now())
                .status("Assigned").build();
        lorRequestRepository.save(lorRequest);
        return LorResponseDTO.builder()
                .requestId(lorRequest.getRequestId())
                .registrationId(lorRequest.getRegistrationId())
                .status(lorRequest.getStatus())
                .facultyId(lorRequest.getFacultyId())
                .draftLor(lorRequest.getDraftLor())
                .requestDate(lorRequest.getRequestDate())
                .build();
    }
    @Override
    public List<LorResponseDTO> fetchLorRequest(String id) {
        List<LorRequest> lorRequests = lorRequestRepository.findByRegistrationId(id);

        return lorRequests.stream()
                .map(lor -> LorResponseDTO.builder()
                        .requestId(lor.getRequestId())
                        .registrationId(lor.getRegistrationId())
                        .status(lor.getStatus())
                        .facultyId(lor.getFacultyId())
                        .draftLor(lor.getDraftLor())
                        .requestDate(lor.getRequestDate())
                        .build())
                .collect(Collectors.toList());
    }



    @Override
    public LorResponseDTO deleteLorRequest(String id) {
        Optional<LorRequest> lorRequestOptional = lorRequestRepository.findById(id);
        if (lorRequestOptional.isEmpty()) {
            throw new ResourceNotFoundException("LoR request not found with id: " + id);
        }
        LorRequest lorRequest = lorRequestOptional.get();
        lorRequestRepository.deleteById(id);

        return LorResponseDTO.builder()
                .requestId(lorRequest.getRequestId())
                .registrationId(lorRequest.getRegistrationId())
                .status(lorRequest.getStatus())
                .facultyId(lorRequest.getFacultyId())
                .requestDate(lorRequest.getRequestDate())
                .build();
    }


    @Override
    public List<LorResponseDTO> getRequestsByFaculty(String facultyId) {
        List<LorRequest> requests = lorRequestRepository.findByFacultyId(facultyId);
        return requests.stream().map(lor -> LorResponseDTO.builder()
                .requestId(lor.getRequestId())
                .registrationId(lor.getRegistrationId())
                .status(lor.getStatus())
                .facultyId(lor.getFacultyId())
                .requestDate(lor.getRequestDate())
//                .draftLor(lor.getDraftLor())
//                .rejectionRemarks(lor.getRejectionRemarks())
//                .finalLor(lor.getFinalLor())
                .build()).collect(Collectors.toList());
    }
    @Override
    public List<LorResponseDTO> getAllRequests() {
        List<LorRequest> requests = lorRequestRepository.findAll();
        return requests.stream().map(lor -> LorResponseDTO.builder()
                .requestId(lor.getRequestId())
                .registrationId(lor.getRegistrationId())
                .status(lor.getStatus())
                .facultyId(lor.getFacultyId())
                .requestDate(lor.getRequestDate())
//                .draftLor(lor.getDraftLor())
//                .rejectionRemarks(lor.getRejectionRemarks())
//                .finalLor(lor.getFinalLor())
                .build()).collect(Collectors.toList());
    }
    @Override
    public LorResponseDTO fetchLorRequestByRequestId(String id) {
        LorRequest lor = lorRequestRepository.findByRequestId(id);
        if (lor == null) {
            throw new ResourceNotFoundException("LoR request not found with id: " + id);
        }

        return LorResponseDTO.builder()
                        .requestId(lor.getRequestId())
                        .registrationId(lor.getRegistrationId())
                        .status(lor.getStatus())
                        .facultyId(lor.getFacultyId())
                        .finalLor(lor.getFinalLor())
                        .draftLor(lor.getDraftLor())
                        .rejectionRemarks(lor.getRejectionRemarks())
                        .requestDate(lor.getRequestDate())
                        .build();
    }

    @Override
    public LorResponseDTO acceptLor(AcceptLorDTO dto) {
        Optional<LorRequest> optional = lorRequestRepository.findById(dto.getRequestId());
        if (optional.isEmpty()) {
            throw new ResourceNotFoundException("LoR request not found with id: " + dto.getRequestId());
        }

        LorRequest lor = optional.get();
        lor.setFinalLor(dto.getFinalLor());
        lor.setStatus("Accepted");
        lorRequestRepository.save(lor);

        return LorResponseDTO.builder()
                .requestId(lor.getRequestId())
                .registrationId(lor.getRegistrationId())
                .facultyId(lor.getFacultyId())
                .finalLor(lor.getFinalLor())
                .status(lor.getStatus())
                .draftLor(lor.getDraftLor())
                .requestDate(lor.getRequestDate())
                .build();
    }

    @Override
    public LorResponseDTO rejectLor(RejectLorDTO dto) {
        Optional<LorRequest> optional = lorRequestRepository.findById(dto.getRequestId());
        if (optional.isEmpty()) {
            throw new ResourceNotFoundException("LoR request not found with id: " + dto.getRequestId());
        }

        LorRequest lor = optional.get();
        lor.setRejectionRemarks(dto.getRejectionRemarks());
        lor.setStatus("Rejected");
        lorRequestRepository.save(lor);

        return LorResponseDTO.builder()
                .requestId(lor.getRequestId())
                .registrationId(lor.getRegistrationId())
                .facultyId(lor.getFacultyId())
                .rejectionRemarks(lor.getRejectionRemarks())
                .status(lor.getStatus())
                .draftLor(lor.getDraftLor())
                .requestDate(lor.getRequestDate())
                .build();
    }



    //    private int getNextRequestId(){
//        Optional<LorRequest> last=lorRequestRepository.findTopByOrderByRequestIdDesc();
//        return last.map(lor->lor.getRequestId()+1).orElse(1001);
//    }
    private String getNextRequestId(String registrationId) {
        Optional<LorRequest> lastRequest = lorRequestRepository.findTopByRegistrationIdOrderByRequestIdDesc(registrationId);

        int nextCount = 1;

        if (lastRequest.isPresent()) {
            String lastId = lastRequest.get().getRequestId();
            String[] parts = lastId.split("-");

            if (parts.length == 3) {
                try {
                    nextCount = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextCount = 1;
                }
            }
        }

        return String.format("LOR-%s-%03d", registrationId, nextCount);  // e.g., LOR-202012345-005
    }

}
