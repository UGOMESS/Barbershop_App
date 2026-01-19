package com.example.agendamentobeleza

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.tasks.Task
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import kotlin.math.*

// Cores do Espaçolaser
val EspacoLaserBlue = Color(0xFF0047BB)
val EspacoLaserDarkBlue = Color(0xFF000033)
val EspacoLaserGold = Color(0xFFD4AF37)
val EspacoLaserLightGray = Color(0xFFF5F5F5)

class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var googleSignInClient: GoogleSignInClient

    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        when {
            permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false) -> { }
            permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false) -> { }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(this, getSharedPreferences("osmdroid", MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = packageName
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .requestProfile()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)

        requestLocationPermissions()

        setContent {
            EspacoLaserTheme {
                MainScreen(fusedLocationClient, googleSignInClient)
            }
        }
    }

    private fun requestLocationPermissions() {
        locationPermissionRequest.launch(
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
        )
    }
}

@Composable
fun EspacoLaserTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = EspacoLaserBlue,
            secondary = EspacoLaserGold,
            background = EspacoLaserLightGray,
            surface = Color.White
        ),
        content = content
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(fusedLocationClient: FusedLocationProviderClient, googleSignInClient: GoogleSignInClient) {
    var selectedTab by remember { mutableStateOf(0) }
    var userAccount by remember { mutableStateOf<GoogleSignInAccount?>(null) }
    var userPoints by remember { mutableStateOf(0) }
    var isPartnerMode by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        userAccount = GoogleSignIn.getLastSignedInAccount(context)
    }

    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task: Task<GoogleSignInAccount> = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            userAccount = task.getResult(ApiException::class.java)
            Toast.makeText(context, "Bem-vindo, ${userAccount?.displayName}!", Toast.LENGTH_SHORT).show()
        } catch (e: ApiException) {
            Log.e("GoogleSignIn", "Erro no login: ${e.statusCode}")
            Toast.makeText(context, "Erro ao fazer login com Google", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        topBar = { if (selectedTab != 4) EspacoLaserTopBar() },
        bottomBar = {
            if (!isPartnerMode) {
                EspacoLaserBottomBar(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            if (isPartnerMode) {
                PartnerRegistrationScreen(onBack = { isPartnerMode = false })
            } else {
                when (selectedTab) {
                    0 -> HomeScreen(fusedLocationClient, userPoints)
                    1 -> IndiqueScreen()
                    2 -> AgendaScreen()
                    3 -> LojasScreen(fusedLocationClient)
                    4 -> MenuScreen(
                        userAccount = userAccount,
                        onLoginClick = { googleSignInLauncher.launch(googleSignInClient.signInIntent) },
                        onLogoutClick = {
                            googleSignInClient.signOut().addOnCompleteListener {
                                userAccount = null
                                Toast.makeText(context, "Sessão encerrada", Toast.LENGTH_SHORT).show()
                            }
                        },
                        onPartnerClick = { isPartnerMode = true }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EspacoLaserTopBar() {
    TopAppBar(
        title = {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(text = "Levuto", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = EspacoLaserBlue)
            }
        },
        navigationIcon = {
            IconButton(onClick = { }) { Icon(Icons.Default.Notifications, contentDescription = null) }
        },
        actions = {
            IconButton(onClick = { }) { Icon(Icons.Default.Search, contentDescription = null) }
            IconButton(onClick = { }) { Icon(Icons.Default.ShoppingCart, contentDescription = null) }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
    )
}

@Composable
fun EspacoLaserBottomBar(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    NavigationBar(containerColor = Color.White) {
        val items = listOf(
            Triple(0, Icons.Default.Home, "Home"),
            Triple(1, Icons.Default.People, "Indique"),
            Triple(2, Icons.Default.CalendarToday, "Agenda"),
            Triple(3, Icons.Default.Place, "Estabelecimentos"),
            Triple(4, Icons.Default.Menu, "Menu")
        )
        items.forEach { (index, icon, label) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onTabSelected(index) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) },
                colors = NavigationBarItemDefaults.colors(selectedIconColor = EspacoLaserBlue, selectedTextColor = EspacoLaserBlue)
            )
        }
    }
}

@Composable
fun HomeScreen(fusedLocationClient: FusedLocationProviderClient, userPoints: Int) {
    var isFemaleSelected by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize().background(EspacoLaserLightGray).verticalScroll(rememberScrollState())) {
        NextAppointmentCard(userPoints)
        PromotionalBannerCarousel()
        GenderToggle(isFemaleSelected = isFemaleSelected, onGenderChange = { isFemaleSelected = it })
        ServiceGrid(isFemaleSelected = isFemaleSelected)
    }
}

@Composable
fun NextAppointmentCard(userPoints: Int) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CalendarToday, contentDescription = null, tint = EspacoLaserBlue, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Próximo agendamento", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = EspacoLaserBlue)
                Text("08/01/2026 10:15", fontSize = 16.sp, color = Color.Black)
            }
            Column(modifier = Modifier.padding(start = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Você tem", fontSize = 12.sp, color = Color.Gray)
                Text("$userPoints", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = EspacoLaserBlue)
                Text("Pontos", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun PromotionalBannerCarousel() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.banner),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.9f
            )
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)),
                            startY = 300f
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "DIVULGUE O SEU ESTABELECIMENTO EM NOSSA PLATAFORMA",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = EspacoLaserGold,
                    textAlign = TextAlign.Center,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Agende com facilidade os horários de seus clientes",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun GenderToggle(isFemaleSelected: Boolean, onGenderChange: (Boolean) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.Center) {
        Button(
            onClick = { onGenderChange(true) },
            colors = ButtonDefaults.buttonColors(containerColor = if (isFemaleSelected) EspacoLaserBlue else Color.White),
            modifier = Modifier.weight(1f).padding(end = 8.dp),
            border = if (!isFemaleSelected) BorderStroke(1.dp, EspacoLaserBlue) else null
        ) { Text("Feminino", color = if (isFemaleSelected) Color.White else EspacoLaserBlue) }

        Button(
            onClick = { onGenderChange(false) },
            colors = ButtonDefaults.buttonColors(containerColor = if (!isFemaleSelected) EspacoLaserBlue else Color.White),
            modifier = Modifier.weight(1f).padding(start = 8.dp),
            border = if (isFemaleSelected) BorderStroke(1.dp, EspacoLaserBlue) else null
        ) { Text("Masculino", color = if (!isFemaleSelected) Color.White else EspacoLaserBlue) }
    }
}

@Composable
fun ServiceGrid(isFemaleSelected: Boolean) {
    val femaleServices = listOf("Corte de Cabelo", "Coloração", "Penteados", "Alisamento e Relaxamento", "Hidratação e Tratamento Capilares", "Design de Sobrancelhas", "Depilação", "Manicure e Pedicure", "Maquiagem", "Alongamento de Cílios", "Acessórios e Produtos")
    val maleServices = listOf("Barba", "Corte de cabelo", "Design de Sobrancelhas", "Barbearia com Corte e Estilo Personalizado", "Corte Infantil", "Coloração de Cabelo ou Barba", "Acessórios e Produtos")

    val services = if (isFemaleSelected) femaleServices else maleServices

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.height(400.dp).padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(services) { service ->
            Card(
                modifier = Modifier.fillMaxWidth().height(100.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(service, fontWeight = FontWeight.Bold, color = EspacoLaserBlue, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun IndiqueScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Indique e Ganhe", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = EspacoLaserBlue)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Ganhe 100 pontos por cada amigo que realizar um serviço!", textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(32.dp))
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Seu código:")
                Text("BELEZA2026", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = EspacoLaserGold)
            }
        }
    }
}

@Composable
fun AgendaScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Meus Agendamentos", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = EspacoLaserBlue)
        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Próximo: 08/01/2026 às 10:15", fontWeight = FontWeight.Bold)
                Text("Serviço: Axilas")
                Text("Local: Unidade Shopping")
            }
        }
    }
}

@Composable
fun LojasScreen(fusedLocationClient: FusedLocationProviderClient) {
    val context = LocalContext.current
    var userLocation by remember { mutableStateOf<GeoPoint?>(null) }
    val establishments = SampleData.getEstablishments()

    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.lastLocation.addOnSuccessListener { loc ->
                loc?.let { userLocation = GeoPoint(it.latitude, it.longitude) }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            AndroidView(factory = { ctx ->
                MapView(ctx).apply {
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)
                    controller.setZoom(14.0)
                    controller.setCenter(userLocation ?: GeoPoint(-23.5505, -46.6333))
                    establishments.forEach { est ->
                        overlays.add(Marker(this).apply { position = GeoPoint(est.latitude, est.longitude); title = est.name })
                    }
                }
            }, modifier = Modifier.fillMaxSize())
        }
        LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(establishments) { EstablishmentCard(it) }
        }
    }
}

@Composable
fun EstablishmentCard(est: EstablishmentData) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Place, contentDescription = null, tint = EspacoLaserBlue)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(est.name, fontWeight = FontWeight.Bold)
                Text(est.address, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    userAccount: GoogleSignInAccount?, 
    onLoginClick: () -> Unit, 
    onLogoutClick: () -> Unit,
    onPartnerClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().background(EspacoLaserLightGray).verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth().background(EspacoLaserBlue).padding(24.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(80.dp), tint = Color.White)
                Text(userAccount?.displayName ?: "Visitante", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                if (userAccount != null) Text(userAccount.email ?: "", color = Color.White.copy(alpha = 0.8f))
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (userAccount == null) {
            Button(onClick = onLoginClick, modifier = Modifier.fillMaxWidth().padding(16.dp)) { Text("Entrar com Google") }
        }
        
        MenuOption(Icons.Default.Person, "Meus Dados") { /* clique */ }
        MenuOption(Icons.Default.History, "Histórico") { /* clique */ }
        MenuOption(Icons.Default.Help, "Ajuda") { /* clique */ }
        
        Divider(modifier = Modifier.padding(vertical = 8.dp))
        
        // Opção para Estabelecimentos
        MenuOption(
            icon = Icons.Default.Storefront, 
            title = "Seja um Parceiro (Cadastrar Loja)", 
            textColor = EspacoLaserBlue,
            onClick = onPartnerClick
        )

        if (userAccount != null) {
            MenuOption(
                icon = Icons.Default.ExitToApp,
                title = "Sair",
                textColor = Color.Red,
                onClick = onLogoutClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartnerRegistrationScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var pixKey by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().background(Color.White).verticalScroll(rememberScrollState())) {
        TopAppBar(
            title = { Text("Cadastro de Estabelecimento", fontSize = 18.sp) },
            navigationIcon = {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = null) }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
        )
        
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Junte-se à nossa plataforma!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = EspacoLaserBlue)
            Text("Preencha os dados abaixo para cadastrar sua unidade.", fontSize = 14.sp, color = Color.Gray)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nome do Estabelecimento") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Store, contentDescription = null) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Endereço Completo") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = pixKey,
                onValueChange = { pixKey = it },
                label = { Text("Chave PIX para Recebimentos") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Payments, contentDescription = null) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail Comercial") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Senha de Acesso") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { 
                    if (name.isNotBlank() && address.isNotBlank()) {
                        // Criar um novo estabelecimento com dados simulados de localização
                        // Em um app real, usaríamos Geocoding para pegar lat/long do endereço
                        val newEst = EstablishmentData(
                            id = System.currentTimeMillis().toString(),
                            name = name,
                            address = address,
                            phone = "Contato via App",
                            latitude = -23.5505 + (Math.random() - 0.5) * 0.1, // Localização aleatória perto de SP
                            longitude = -46.6333 + (Math.random() - 0.5) * 0.1,
                            rating = 5.0f,
                            reviewCount = 0,
                            priceRange = "$$",
                            services = listOf(Service("Serviço Inicial", 50.0, 30)),
                            openHour = 9,
                            closeHour = 18
                        )
                        SampleData.addEstablishment(newEst)
                        Toast.makeText(context, "Estabelecimento cadastrado com sucesso!", Toast.LENGTH_LONG).show()
                        onBack()
                    } else {
                        Toast.makeText(context, "Preencha o nome e o endereço!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("CADASTRAR ESTABELECIMENTO", fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            TextButton(onClick = { /* Lógica de login para quem já é parceiro */ }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text("Já sou parceiro? Fazer Login", color = EspacoLaserBlue)
            }
        }
    }
}

@Composable
fun MenuOption(icon: ImageVector, title: String, textColor: Color = Color.Black, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp).clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = if (textColor == Color.Red) Color.Red else if (textColor == EspacoLaserBlue) EspacoLaserBlue else EspacoLaserBlue)
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, color = textColor, modifier = Modifier.weight(1f))
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray)
        }
    }
}
