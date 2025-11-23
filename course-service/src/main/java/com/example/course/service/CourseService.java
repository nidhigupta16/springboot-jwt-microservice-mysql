package com.example.course.service;

import com.example.course.dto.CourseRequest;
import com.example.course.entity.Course;
import com.example.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository repo;

    public Course createCourse(CourseRequest request) {
        Course c = new Course();
        c.setTitle(request.getTitle());
        c.setDescription(request.getDescription());
        c.setInstructor(request.getInstructor());
        c.setDuration(request.getDuration());
        return repo.save(c);
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Course getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }
}
