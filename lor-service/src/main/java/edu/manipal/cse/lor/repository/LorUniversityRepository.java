package edu.manipal.cse.lor.repository;

import edu.manipal.cse.lor.entity.LorUniversity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LorUniversityRepository extends JpaRepository<LorUniversity,Long> {
}
