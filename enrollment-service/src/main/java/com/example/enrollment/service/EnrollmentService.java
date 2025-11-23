package com.example.enrollment.service;

import com.example.enrollment.dto.EnrollRequest;
import com.example.enrollment.entity.Enrollment;
import com.example.enrollment.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository repo;

    public Enrollment enroll(String username, EnrollRequest request) {
        // avoid duplicate enroll
        repo.findByUsernameAndCourseId(username, request.getCourseId()).ifPresent(e -> {
            throw new RuntimeException("Already enrolled");
        });

        Enrollment e = new Enrollment();
        e.setCourseId(request.getCourseId());
        e.setUsername(username);
        e.setEnrolledAt(Instant.now());
        return repo.save(e);
    }

    public List<Enrollment> getUserEnrollments(String username) {
        return repo.findByUsername(username);
    }

    public void unenroll(String username, Long courseId) {
        Enrollment e = repo.findByUsernameAndCourseId(username, courseId)
                .orElseThrow(() -> new RuntimeException("Not enrolled"));
        repo.delete(e);
    }

    public List<Enrollment> getAllEnrollments() {
        return repo.findAll();
    }

    public List<Enrollment> getEnrollmentsByCourse(Long courseId) {
        return repo.findByCourseId(courseId);
    }
}
