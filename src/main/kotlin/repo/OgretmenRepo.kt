package com.dicle.okul_yonetim.repo

import com.dicle.okul_yonetim.model.Ogretmen
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OgretmenRepo : JpaRepository<Ogretmen, Long>