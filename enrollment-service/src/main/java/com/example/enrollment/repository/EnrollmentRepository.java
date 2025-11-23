package com.example.enrollment.repository;

import com.example.enrollment.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUsername(String username);

    Optional<Enrollment> findByUsernameAndCourseId(String username, Long courseId);

    List<Enrollment> findByCourseId(Long courseId);
}
