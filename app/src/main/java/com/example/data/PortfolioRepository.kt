package com.example.data

import com.example.R

class PortfolioRepository {
    fun getPortfolioData(): PortfolioData = PortfolioData(
        skills = listOf(
            SkillItem(
                id = "fotografi",
                title = "Fotografi",
                subtitle = "Menangkap Momen & Cahaya",
                description = "Berpengalaman memotret dokumentasi acara kampus, potret candid, serta detail estetik dengan komposisi yang bersih dan terasa hidup.",
                highlights = listOf("Dokumentasi Acara", "Potret Natural", "Komposisi Visual"),
                accentTone = AccentTone.PINK,
            ),
            SkillItem(
                id = "editing",
                title = "Editing",
                subtitle = "Foto & Video Digital",
                description = "Menyunting warna foto, menata ritme video pendek, dan merapikan konten komunikasi digital agar pesan tersampaikan dengan jelas dan estetik.",
                highlights = listOf("Color Grading", "Reels & Konten Sosial", "Layout Rapi"),
                accentTone = AccentTone.GREEN,
            ),
            SkillItem(
                id = "menggambar",
                title = "Menggambar",
                subtitle = "Ilustrasi & Sketsa Hangat",
                description = "Menumpahkan ide lewat sketsa tangan dan ilustrasi digital bertema botani, aktivitas harian, serta karakter kucing yang menggemaskan.",
                highlights = listOf("Ilustrasi Digital", "Sketsa Harian", "Doodle Karakter"),
                accentTone = AccentTone.PINK,
            ),
        ),
        artworks = listOf(
            ArtworkItem(
                id = "meja_kreatif",
                title = "Sudut Meja & Lensa Pagi",
                medium = "Ilustrasi Digital • Gouache & Garis Halus",
                description = "Terinspirasi dari meja kerja favorit sebelum memulai hari: secangkir teh hangat, bunga pink dalam vas hijau sage, dan kamera yang siap mengabadikan cerita.",
                drawableRes = R.drawable.img_karya_sketch_one,
                tags = listOf("Suka Menggambar", "Botani", "Palet Pink & Hijau"),
                accentTone = AccentTone.PINK,
            ),
            ArtworkItem(
                id = "kucing_sketsa",
                title = "Catatan Sore Bersama Kucing",
                medium = "Ilustrasi Pastel & Pensil Warna",
                description = "Karya personal tentang momen tenang saat menulis catatan kuliah ditemani kucing yang tertidur pulas di atas buku sketsa.",
                drawableRes = R.drawable.img_karya_sketch_two,
                tags = listOf("Ilustrasi Kucing", "Sketsa", "Nuansa Kalem"),
                accentTone = AccentTone.GREEN,
            ),
            ArtworkItem(
                id = "taman_si_manis",
                title = "Si Manis di Taman Rimbun",
                medium = "Ilustrasi Cat Air Digital",
                description = "Menggambarkan ketenangan dan keceriaan sederhana: seekor kucing ramah yang duduk santai di antara daun hijau dan kelopak bunga sakura.",
                drawableRes = R.drawable.img_cozy_cat,
                tags = listOf("Kucing Lucu", "Ceria & Kalem", "Cat Air"),
                accentTone = AccentTone.PINK,
            ),
        ),
    )
}
