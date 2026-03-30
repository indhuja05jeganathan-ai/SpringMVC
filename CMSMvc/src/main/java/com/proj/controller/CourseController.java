package com.proj.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.proj.entity.Course;
import com.proj.service.CourseService;

@Controller
@RequestMapping("/")
public class CourseController {

    private final CourseService service;

    // ✅ Constructor Injection (Best Practice)
    public CourseController(CourseService service) {
        this.service = service;
    }

    // 🏠 Home Page
    @GetMapping
    public String home(Model model) {

        List<Course> list = service.getCourses();
        model.addAttribute("courses", list);

        return "home";
    }

    // ➕ Add Page
    @GetMapping("/add")
    public String addPage(Model model) {

        model.addAttribute("course", new Course());
        return "addCourse";
    }

    // 💾 Save
    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course,
                             Model model) {

        try {
            service.saveCourse(course);
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "addCourse"; // 🔥 stay on same page
        }
    }

    // ❌ Delete
    @GetMapping("/delete")
    public String deleteCourse(@RequestParam("id") int id) {

        service.deleteCourse(id);
        return "redirect:/";
    }

    // ✏️ Edit Page
    @GetMapping("/edit")
    public String editCourse(@RequestParam("id") int id, Model model) {

        return service.getCourseById(id)
                .map(course -> {
                    model.addAttribute("course", course);
                    return "editCourse";
                })
                .orElse("redirect:/"); // 🔥 clean Optional handling
    }

    // 🔄 Update
    @PostMapping("/update")
    public String updateCourse(@ModelAttribute("course") Course course,
                               Model model) {

        boolean updated = service.updateCourse(course);

        if (!updated) {
            model.addAttribute("error", "Course not found");
            return "editCourse"; // 🔥 stay in edit page
        }

        return "redirect:/";
    }
}