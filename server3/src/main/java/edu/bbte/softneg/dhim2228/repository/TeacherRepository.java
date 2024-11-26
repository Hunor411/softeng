package edu.bbte.softneg.dhim2228.repository;

import edu.bbte.softneg.dhim2228.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
