package edu.manipal.cse.lor.repository;

import edu.manipal.cse.lor.entity.LorRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LorRequestRepository extends JpaRepository<LorRequest,String> {

    Optional<LorRequest> findTopByOrderByRequestIdDesc();
    Optional<LorRequest> findTopByRegistrationIdOrderByRequestIdDesc(String registrationId);
    LorRequest findByRequestId(String requestId);
//    Page<LorRequest> findByRegistrationId(String registrationId,Pageable pageable);
    List<LorRequest> findByRegistrationId(String registrationId);
    List<LorRequest> findByFacultyId(String facultyId);


//    Optional<LorRequest> findByRequestId(int id);
}
