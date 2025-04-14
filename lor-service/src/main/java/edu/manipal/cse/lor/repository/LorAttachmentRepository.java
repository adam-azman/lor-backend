package edu.manipal.cse.lor.repository;

import edu.manipal.cse.lor.entity.LorAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LorAttachmentRepository extends JpaRepository<LorAttachment,Long> {
    int countByRegistrationId(String id);
//    List<LorAttachment> findByRegistrationId(String registrationId);

}
