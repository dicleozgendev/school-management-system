package com.dicle.school_management.controller

import com.dicle.school_management.model.Teacher
import com.dicle.school_management.service.TeacherService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/teachers") // We'll hit this endpoint from Postman
class TeacherController(private val teacherService: TeacherService) {

    // Lists all teachers
    @GetMapping
    fun list(): List<Teacher> = teacherService.getAll()

    // Adds a new teacher
    @PostMapping
    fun add(@RequestBody teacher: Teacher): Teacher = teacherService.save(teacher)
}
