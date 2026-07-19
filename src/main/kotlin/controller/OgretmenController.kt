package com.dicle.okul_yonetim.controller

import com.dicle.okul_yonetim.model.Ogretmen
import com.dicle.okul_yonetim.servis.OgretmenServis
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/ogretmenler") // Postman'den bu adrese vuracağız
class OgretmenController(private val ogretmenServis: OgretmenServis) {

    // Bütün öğretmenleri listeler
    @GetMapping
    fun liste(): List<Ogretmen> = ogretmenServis.hepsiniGetir()

    // Yeni öğretmen ekler
    @PostMapping
    fun ekle(@RequestBody ogretmen: Ogretmen): Ogretmen = ogretmenServis.kaydet(ogretmen)
}