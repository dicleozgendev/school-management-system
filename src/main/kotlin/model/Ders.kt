package com.dicle.okul_yonetim.model

import jakarta.persistence.*
import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@Entity
class Ders(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var dersAdi: String = "",
    var kredi: Int = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ogretmen_id")
    @JsonIgnoreProperties("dersler") // Karşılıklı döngü kesici
    var ogretmen: Ogretmen? = null
)