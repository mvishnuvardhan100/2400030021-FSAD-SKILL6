package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository repository;

    @Override
    public Course addCourse(Course course) {
        return repository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    @Override
    public Optional<Course> getCourseById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Course existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        existing.setTitle(course.getTitle());
        existing.setDuration(course.getDuration());
        existing.setFee(course.getFee());

        return repository.save(existing);
    }

    @Override
    public void deleteCourse(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Course not found");
        }
        repository.deleteById(id);
    }

    @Override
    public List<Course> searchCourses(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}