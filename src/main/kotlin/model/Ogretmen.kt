package com.dicle.okul_yonetim.model

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@Entity
class Ogretmen(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var ad: String = "",
    var soyad: String = "",
    var brans: String = "",

    @OneToMany(mappedBy = "ogretmen", cascade = [CascadeType.ALL])
    @JsonIgnoreProperties("ogretmen") // ÖDEVDEKİ KRİTİK NOT: Sonsuz döngü önlemi!
    var dersler: List<Ders> = mutableListOf()
)