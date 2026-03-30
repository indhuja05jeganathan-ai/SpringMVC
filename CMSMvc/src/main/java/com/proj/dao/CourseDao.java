package com.proj.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.proj.entity.Course;

@Repository
public class CourseDao {

    private static List<Course> list = new ArrayList<>();

    static {

        Course c = new Course();

        c.setId(1);
        c.setName("Java");
        c.setInstructor("Dhinesh");

        list.add(c);
    }

    public List<Course> getCourses() {
        return list;
    }
    public void saveCourse(Course course) { 
    	list.add(course);
    }
    public void deleteCourse(int id) {

        list.removeIf(c -> c.getId() == id);
    }
}