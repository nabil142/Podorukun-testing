package com.example.demoproduct.data

import com.example.demoproduct.model.ProgressGallery
import com.example.demoproduct.model.Property

object DummyData {

    val properties = listOf(

        Property(
            id = 1,
            projectName = "Sultan Regency",
            unitCode = "A1-01",
            location = "Padang",
            progress = 65,
            stage = "Finishing",
            image = "https://images.unsplash.com/photo-1568605114967-8130f3a36994"
        )
    )

    val progressGallery = listOf(

        ProgressGallery(
            title = "Pondasi",
            date = "12 Mei 2026",
            description = "Pengerjaan pondasi rumah telah selesai dilakukan dengan kualitas beton bertulang yang sesuai standar konstruksi.",

            images = listOf(
                "https://images.unsplash.com/photo-1505693416388-ac5ce068fe85",
                "https://images.unsplash.com/photo-1494526585095-c41746248156",
                "https://images.unsplash.com/photo-1484154218962-a197022b5858"
            )
        ),

        ProgressGallery(
            title = "Struktur",
            date = "20 Mei 2026",
            description = "Pengerjaan struktur utama rumah meliputi kolom, balok dan dinding utama bangunan.",

            images = listOf(
                "https://images.unsplash.com/photo-1512917774080-9991f1c4c750",
                "https://images.unsplash.com/photo-1570129477492-45c003edd2be",
                "https://images.unsplash.com/photo-1568605114967-8130f3a36994"
            )
        ),

        ProgressGallery(
            title = "Finishing",
            date = "02 Juni 2026",
            description = "Tahap finishing meliputi pemasangan keramik, pengecatan dan perapihan interior rumah.",

            images = listOf(
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688",
                "https://images.unsplash.com/photo-1480074568708-e7b720bb3f09",
                "https://images.unsplash.com/photo-1494526585095-c41746248156"
            )
        )
    )
}