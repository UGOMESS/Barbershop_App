package com.example.agendamentobeleza

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class MapsActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    
    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        when {
            permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false) -> {
                // Permissão concedida
            }
            permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false) -> {
                // Permissão aproximada concedida
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Configurar OSMDroid
        Configuration.getInstance().load(this, getSharedPreferences("osmdroid", MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = packageName
        
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        
        // Solicitar permissões
        requestLocationPermissions()
        
        setContent {
            MaterialTheme {
                MapScreen(fusedLocationClient)
            }
        }
    }
    
    private fun requestLocationPermissions() {
        locationPermissionRequest.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }
}

@Composable
fun MapScreen(fusedLocationClient: FusedLocationProviderClient) {
    val context = LocalContext.current
    var userLocation by remember { mutableStateOf<GeoPoint?>(null) }
    
    // Estabelecimentos de exemplo (coordenadas brasileiras)
    val establishments = remember {
        listOf(
            EstablishmentMarker("1", "Barbearia Premium", GeoPoint(-23.5505, -46.6333), "Rua das Flores, 100"),
            EstablishmentMarker("2", "Salão de Beleza VIP", GeoPoint(-23.5489, -46.6388), "Av. Central, 500"),
            EstablishmentMarker("3", "Corte Moderno", GeoPoint(-23.5558, -46.6396), "Rua 10, 250"),
            EstablishmentMarker("4", "Espaço Laser Premium", GeoPoint(-23.5615, -46.6565), "Av. Paulista, 1000")
        )
    }
    
    // Obter localização do usuário
    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                location?.let {
                    userLocation = GeoPoint(it.latitude, it.longitude)
                }
            }
        }
    }
    
    Column(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { ctx ->
                MapView(ctx).apply {
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)
                    
                    // Centralizar no Brasil (São Paulo) por padrão
                    val defaultLocation = userLocation ?: GeoPoint(-23.5505, -46.6333)
                    controller.setZoom(15.0)
                    controller.setCenter(defaultLocation)
                    
                    // Adicionar marcadores de estabelecimentos
                    establishments.forEach { establishment ->
                        val marker = Marker(this).apply {
                            position = establishment.location
                            title = establishment.name
                            snippet = establishment.address
                            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        }
                        overlays.add(marker)
                    }
                    
                    // Adicionar marcador de localização do usuário
                    userLocation?.let { location ->
                        val userMarker = Marker(this).apply {
                            position = location
                            title = "Você está aqui"
                            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                        }
                        overlays.add(userMarker)
                        controller.setCenter(location)
                    }
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

data class EstablishmentMarker(
    val id: String,
    val name: String,
    val location: GeoPoint,
    val address: String
)
