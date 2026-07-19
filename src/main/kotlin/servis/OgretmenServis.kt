package com.dicle.okul_yonetim.servis

import com.dicle.okul_yonetim.model.Ogretmen
import com.dicle.okul_yonetim.repo.OgretmenRepo
import org.springframework.stereotype.Service

@Service
class OgretmenServis(private val ogretmenRepo: OgretmenRepo) {

    // Bütün öğretmenleri listeleme
    fun hepsiniGetir(): List<Ogretmen> = ogretmenRepo.findAll()

    // Yeni öğretmen kaydetme
    fun kaydet(ogretmen: Ogretmen): Ogretmen = ogretmenRepo.save(ogretmen)
}