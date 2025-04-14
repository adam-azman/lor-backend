package edu.manipal.cse.lor.service;

import edu.manipal.cse.lor.dto.FetchLorRequestDto;
import edu.manipal.cse.lor.dto.FetchLorResponseDto;
import edu.manipal.cse.lor.dto.LorResponseDto;
import edu.manipal.cse.lor.dto.LorRequestDto;
import edu.manipal.cse.lor.entity.LorRequest;
import lombok.Data;


public interface LorRequestService {
    LorResponseDto submitLorRequest(LorRequestDto requestDto);
    FetchLorResponseDto fetchLorRequest(FetchLorRequestDto requestDto,int page,int size);
    LorResponseDto deleteLorRequest(int id);
    LorResponseDto updateRequestStatus(int requestID,String status);
}
