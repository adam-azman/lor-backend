package edu.manipal.cse.alumni.repository;

import edu.manipal.cse.alumni.entity.Alumni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;


@Repository
public interface AlumniRepository extends JpaRepository<Alumni,String> {
    Optional<Alumni> findByRegistrationIdAndDateOfBirth(String registrationId, LocalDate dateOfBirth);
    Optional<Alumni> findByRegistrationId(String registrationId);
}
