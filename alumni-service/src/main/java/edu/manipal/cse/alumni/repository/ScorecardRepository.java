package edu.manipal.cse.alumni.repository;

import edu.manipal.cse.alumni.entity.Scorecard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScorecardRepository extends JpaRepository<Scorecard,Long> {
    List<Scorecard> findByRegistrationId(String Id);
    int countByRegistrationId(String Id);
}
