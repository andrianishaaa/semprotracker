package com.example.semprotracker

import java.io.Serializable

data class SemproItem(
    val id: Int,
    val namaMahasiswa: String,
    val npm: String,
    val judulSeminar: String,
    val hariTanggal: String,
    val waktu: String,
    val tempat: String,
    val pembimbing1: String,
    val pembimbing2: String,
    val penguji: String,
    val keterangan: String
) : Serializable
