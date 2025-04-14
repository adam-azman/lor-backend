package edu.manipal.cse.alumni.repository;

import edu.manipal.cse.alumni.entity.EmploymentDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmploymentDetailsRepository extends JpaRepository<EmploymentDetail,Long> {
    Optional<EmploymentDetail> findByRegistrationId(String id);
}
