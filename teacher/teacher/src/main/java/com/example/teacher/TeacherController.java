package com.example.teacher;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/teacher")
@CrossOrigin(origins = "*")
public class TeacherController {

    private List<Teacher> teachers = new ArrayList<>();

    // ✅ CREATE
    @PostMapping
    public String addTeacher(@RequestBody Teacher teacher) {
        teachers.add(teacher);
        return "Teacher added successfully";
    }

    // ✅ READ ALL
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return teachers;
    }

    @PutMapping("/{id}")
    public String updateTeacher(
            @PathVariable int id,
            @RequestBody Teacher updatedTeacher) {

        for (Teacher t : teachers) {
            if (t.getId() == id) {
                t.setName(updatedTeacher.getName());
                t.setSubject(updatedTeacher.getSubject());
                return "Teacher Updated Successfully";
            }
        }
        return "Teacher Not Found";
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable int id) {

        teachers.removeIf(t -> t.getId() == id);
        return "Teacher deleted successfully";
    }
}
