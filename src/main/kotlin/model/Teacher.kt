package com.dicle.school_management.model

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@Entity
class Teacher(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var firstName: String = "",
    var lastName: String = "",
    var branch: String = "",

    @OneToMany(mappedBy = "teacher", cascade = [CascadeType.ALL])
    @JsonIgnoreProperties("teacher") // CRITICAL NOTE: prevents the infinite recursion!
    var courses: List<Course> = mutableListOf()
)
