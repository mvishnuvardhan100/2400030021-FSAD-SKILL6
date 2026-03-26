package com.klu.service;

import java.util.List;
import java.util.Optional;

import com.klu.model.Course;

public interface CourseService {

    Course addCourse(Course course);

    List<Course> getAllCourses();

    Optional<Course> getCourseById(Long id);

    Course updateCourse(Long id, Course course);

    void deleteCourse(Long id);

    List<Course> searchCourses(String title);
}