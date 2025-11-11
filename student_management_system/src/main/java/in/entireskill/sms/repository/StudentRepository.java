package in.entireskill.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import in.entireskill.sms.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Custom query methods (if needed) can be added here
}