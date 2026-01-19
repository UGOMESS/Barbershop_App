package com.example.agendamentobeleza

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import kotlin.math.*

/**
 * Utilitários para o aplicativo Agendamento Beleza
 */

object LocationUtils {
    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371.0 // Raio da Terra em km
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return r * c
    }
}

object SampleData {
    // Lista mutável para permitir adicionar novos estabelecimentos em tempo de execução
    private val _establishments = mutableStateListOf<EstablishmentData>(
        EstablishmentData(
            id = "1",
            name = "Barbearia Premium",
            address = "Rua das Flores, 100 - Centro",
            phone = "+5511999999001",
            latitude = -23.5505,
            longitude = -46.6333,
            rating = 4.5f,
            reviewCount = 120,
            priceRange = "$$",
            services = listOf(
                Service("Corte Masculino", 60.0, 30),
                Service("Barba", 40.0, 20),
                Service("Corte + Barba", 90.0, 45)
            ),
            openHour = 8,
            closeHour = 20
        ),
        EstablishmentData(
            id = "2",
            name = "Salão de Beleza VIP",
            address = "Av. Central, 500 - Jardins",
            phone = "+5511999999002",
            latitude = -23.5489,
            longitude = -46.6388,
            rating = 4.8f,
            reviewCount = 250,
            priceRange = "$$$",
            services = listOf(
                Service("Corte Feminino", 80.0, 45),
                Service("Escova", 60.0, 40),
                Service("Manicure", 35.0, 30),
                Service("Pedicure", 40.0, 40)
            ),
            openHour = 9,
            closeHour = 19
        ),
        EstablishmentData(
            id = "3",
            name = "Corte Moderno",
            address = "Rua 10, 250 - Vila Mariana",
            phone = "+5511999999003",
            latitude = -23.5558,
            longitude = -46.6396,
            rating = 4.2f,
            reviewCount = 85,
            priceRange = "$",
            services = listOf(
                Service("Corte Simples", 40.0, 25),
                Service("Barba", 30.0, 15),
                Service("Sobrancelha", 20.0, 10)
            ),
            openHour = 8,
            closeHour = 18
        ),
        EstablishmentData(
            id = "4",
            name = "Espaço Laser Premium",
            address = "Av. Paulista, 1000 - Bela Vista",
            phone = "+5511999999004",
            latitude = -23.5615,
            longitude = -46.6565,
            rating = 4.9f,
            reviewCount = 340,
            priceRange = "$$$$",
            services = listOf(
                Service("Depilação a Laser - Corpo", 300.0, 60),
                Service("Depilação a Laser - Rosto", 150.0, 30),
                Service("Limpeza de Pele", 200.0, 90),
                Service("Tratamento Facial", 250.0, 60)
            ),
            openHour = 10,
            closeHour = 21
        )
    )

    fun getEstablishments(): List<EstablishmentData> = _establishments

    fun addEstablishment(establishment: EstablishmentData) {
        _establishments.add(establishment)
    }
}

data class EstablishmentData(
    val id: String,
    val name: String,
    val address: String,
    val phone: String,
    val latitude: Double,
    val longitude: Double,
    val rating: Float,
    val reviewCount: Int,
    val priceRange: String,
    val services: List<Service>,
    val openHour: Int,
    val closeHour: Int
)

data class Service(
    val name: String,
    val price: Double,
    val durationMinutes: Int
)
