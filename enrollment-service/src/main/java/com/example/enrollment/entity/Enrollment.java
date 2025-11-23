package com.example.enrollment.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.Instant;

@Entity
@Table(name = "enrollments")
@Data
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Reference to CourseService.course id
    @Column(nullable = false)
    private Long courseId;

    // username (from JWT subject)
    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private Instant enrolledAt;
}
