package com.dicle.school_management.service

import com.dicle.school_management.model.Teacher
import com.dicle.school_management.repo.TeacherRepository
import org.springframework.stereotype.Service

@Service
class TeacherService(private val teacherRepository: TeacherRepository) {

    // List all teachers
    fun getAll(): List<Teacher> = teacherRepository.findAll()

    // Save a new teacher
    fun save(teacher: Teacher): Teacher = teacherRepository.save(teacher)
}
