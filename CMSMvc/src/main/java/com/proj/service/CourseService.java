package com.proj.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.proj.entity.Course;

@Service
public class CourseService {

    // 🔥 Thread-safe list
    private final List<Course> list = new CopyOnWriteArrayList<>();

    // 🔥 Auto ID generator
    private final AtomicInteger idCounter = new AtomicInteger(3);

    // ✅ Initial data
    public CourseService() {
        list.add(new Course(1, "Java", "John"));
        list.add(new Course(2, "Spring", "David"));
    }

    // ✅ Get all courses
    public List<Course> getCourses() {
        return List.copyOf(list); // immutable safe copy
    }

    // ✅ Save (Add)
    public Course saveCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        // 🔥 Auto-generate ID
        course.setId(idCounter.getAndIncrement());

        list.add(course);
        return course;
    }

    // ✅ Delete
    public boolean deleteCourse(int id) {
        return list.removeIf(c -> c.getId() == id);
    }

    // ✅ Get by ID
    public Optional<Course> getCourseById(int id) {
        return list.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    // ✅ Update
    public boolean updateCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        return list.stream()
                .filter(c -> c.getId() == course.getId())
                .findFirst()
                .map(existing -> {
                    existing.setName(course.getName());
                    existing.setInstructor(course.getInstructor());
                    return true;
                })
                .orElse(false);
    }
}