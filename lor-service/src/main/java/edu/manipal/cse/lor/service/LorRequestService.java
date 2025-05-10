package edu.manipal.cse.lor.service;

import edu.manipal.cse.lor.dto.*;
import edu.manipal.cse.lor.entity.LorRequest;
import lombok.Data;

import java.util.List;


public interface LorRequestService {
    LorResponseDto submitLorRequest(LorRequestDto requestDto);
//    FetchLorResponseDto fetchLorRequest(FetchLorRequestDto requestDto,int page,int size);
    LorResponseDto deleteLorRequest(String id);
    LorResponseDto updateRequestStatus(String requestID,String status);
    List<LorResponseDto> getAllRequests();
    List<LorResponseDto> getRequestsByFaculty(String facultyId);
    List<LorResponseDto> fetchLorRequest(String id);
    LorResponseDto fetchLorRequestByRequestId(String id);
    LorResponseDto acceptLor(AcceptLorDto dto);
    LorResponseDto rejectLor(RejectLorDto dto);

}
