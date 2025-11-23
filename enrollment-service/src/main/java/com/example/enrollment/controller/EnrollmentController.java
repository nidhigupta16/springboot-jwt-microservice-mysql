package com.example.enrollment.controller;

import com.example.enrollment.dto.EnrollRequest;
import com.example.enrollment.entity.Enrollment;
import com.example.enrollment.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService service;

    // enroll current user to a course
    @PostMapping
    public ResponseEntity<Enrollment> enroll(@RequestBody EnrollRequest request) {
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Enrollment created = service.enroll(username, request);
        return ResponseEntity.ok(created);
    }

    // list enrollments of current user
    @GetMapping("/me")
    public ResponseEntity<List<Enrollment>> myEnrollments() {
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(service.getUserEnrollments(username));
    }

    // unenroll
    @DeleteMapping("/{courseId}")
    public ResponseEntity<Void> unenroll(@PathVariable Long courseId) {
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        service.unenroll(username, courseId);
        return ResponseEntity.noContent().build();
    }

    // admin: list all enrollments (protected - only reachable with valid JWT)
    @GetMapping
    public ResponseEntity<List<Enrollment>> allEnrollments() {
        return ResponseEntity.ok(service.getAllEnrollments());
    }

    // optional: get enrollments by course id
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<Enrollment>> byCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(service.getEnrollmentsByCourse(courseId));
    }
}
