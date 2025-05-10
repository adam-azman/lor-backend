package edu.manipal.cse.lor.service;

import edu.manipal.cse.lor.dto.*;

import java.util.List;


public interface LorRequestService {
    LorResponseDTO submitLorRequest(LorRequestDTO requestDto);

    LorResponseDTO deleteLorRequest(String id);

    List<LorResponseDTO> getAllRequests();
    List<LorResponseDTO> getRequestsByFaculty(String facultyId);
    List<LorResponseDTO> fetchLorRequest(String id);
    LorResponseDTO fetchLorRequestByRequestId(String id);
    LorResponseDTO acceptLor(AcceptLorDTO dto);
    LorResponseDTO rejectLor(RejectLorDTO dto);

}
