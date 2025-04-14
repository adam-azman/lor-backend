package edu.manipal.cse.lor.repository;

import edu.manipal.cse.lor.entity.LorRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LorRequestRepository extends JpaRepository<LorRequest,Integer> {

    Optional<LorRequest> findTopByOrderByRequestIdDesc();
    Page<LorRequest> findByRegistrationId(String registrationId,Pageable pageable);
//    Optional<LorRequest> findByRequestId(int id);
}
