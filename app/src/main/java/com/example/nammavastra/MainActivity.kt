package com.example.nammavastra

import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast

import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import com.example.nammavastra.navigation.AppNavigation
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.AsyncImage

import com.google.firebase.firestore.FirebaseFirestore

import kotlinx.coroutines.launch
import com.example.nammavastra.screens.RoleSelectionScreen
import com.example.nammavastra.screens.CustomerRegisterScreen
import com.example.nammavastra.screens.SellerRegisterScreen
import com.example.nammavastra.screens.HomeScreen
import com.example.nammavastra.navigation.AppNavigation
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            AppNavigation()
        }
    }
}

data class SareeItem(

    val sareeName: String = "",
    val weaverName: String = "",
    val price: String = "",
    val story: String = "",
    val imageUri: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NammaVastraApp() {

    var userName by remember {
        mutableStateOf("")
    }

    var loggedIn by remember {
        mutableStateOf(false)
    }

    if (!loggedIn) {

        LoginScreen(
            userName = userName,
            onNameChange = {
                userName = it
            },
            onEnter = {

                if (userName.isNotEmpty()) {

                    loggedIn = true
                }
            }
        )
    }

    else {

        val drawerState =
            rememberDrawerState(
                DrawerValue.Closed
            )

        val scope =
            rememberCoroutineScope()

        ModalNavigationDrawer(

            drawerState = drawerState,

            drawerContent = {

                ModalDrawerSheet {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .size(90.dp)
                                .background(
                                    Color(0xFF8E24AA),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                userName.first().toString(),
                                color = Color.White,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            userName,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )

                        Text(
                            "Handloom Weaver"
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text("🧵 Active Fashion Creator")
                        Text("🎨 Modern Saree Trends")
                        Text("💰 Fair Retail Pricing")
                        Text("🌍 Global Marketplace")
                        Text("📱 WhatsApp Support")
                        Text("🏵️ Ilkal Heritage")

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            "Namma Vastra empowers local weavers by connecting them directly to urban boutiques and fashion buyers."
                        )
                    }
                }
            }

        ) {

            Scaffold(

                topBar = {

                    TopAppBar(

                        title = {

                            Text(
                                "Namma-Vastra"
                            )
                        },

                        navigationIcon = {

                            IconButton(

                                onClick = {

                                    scope.launch {

                                        drawerState.open()
                                    }
                                }
                            ) {

                                Icon(
                                    Icons.Default.Menu,
                                    contentDescription = null
                                )
                            }
                        }
                    )
                }

            ) { padding ->

                MainScreen(
                    userName = userName,
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
fun LoginScreen(
    userName: String,
    onNameChange: (String) -> Unit,
    onEnter: () -> Unit
) {

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFF8E1C4),
                        Color(0xFFF5C06B)
                    )
                )
            ),

        contentAlignment = Alignment.Center
    ) {

        Column(

            modifier = Modifier
                .padding(20.dp)
                .background(
                    Color(0xFFF3EEF7),
                    RoundedCornerShape(28.dp)
                )
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                "🧵 Namma-Vastra",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF8E24AA)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Weaver To Fashion Market"
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(

                value = userName,

                onValueChange = {
                    onNameChange(it)
                },

                label = {
                    Text("Enter Your Name")
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(

                onClick = {
                    onEnter()
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        Color(0xFFD84315)
                )
            ) {

                Text(
                    "ENTER APP"
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    userName: String,
    modifier: Modifier = Modifier
) {

    val firestore =
        FirebaseFirestore.getInstance()

    val sareeList =
        remember {
            mutableStateListOf<SareeItem>()
        }

    LaunchedEffect(Unit) {

        firestore.collection("loom_gallery")
            .addSnapshotListener { value, error ->

                if (value != null) {

                    sareeList.clear()

                    for (doc in value.documents) {

                        val item =
                            doc.toObject(
                                SareeItem::class.java
                            )

                        if (item != null) {

                            sareeList.add(item)
                        }
                    }
                }
            }
    }

    LazyColumn(

        modifier = modifier
            .fillMaxSize()
            .background(
                Color(0xFFF8EFE7)
            )

    ) {

        item {

            Text(
                "Welcome $userName 👋",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }

        item {

            TrendBoard()
        }

        item {

            PriceCalculator()
        }

        item {

            WeaverStorySection()
        }

        item {

            SareeUploadSection()
        }

        item {

            Text(
                "✨ Loom Gallery",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(sareeList) { item ->

            SareeCard(item)
        }

        item {

            Spacer(
                modifier = Modifier.height(100.dp)
            )
        }
    }
}

@Composable
fun TrendBoard() {

    val trendList = listOf(

        Pair(
            "https://images.unsplash.com/photo-1610030469983-98e550d6193c",
            "Pastel Wedding Collection"
        ),

        Pair(
            "https://images.unsplash.com/photo-1583391733981-84984066d7c3",
            "Grey Urban Silk Trend"
        ),

        Pair(
            "https://images.unsplash.com/photo-1603251579431-8041402bdeda",
            "Modern Designer Handloom"
        )
    )

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            "🎨 Trend Board",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyRow {

            items(trendList) { item ->

                Card(

                    modifier = Modifier
                        .padding(end = 14.dp)
                        .width(260.dp),

                    shape = RoundedCornerShape(24.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF1ECF5)
                    )
                ) {

                    Column {

                        AsyncImage(

                            model = item.first,

                            contentDescription = null,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp),

                            contentScale = ContentScale.Crop
                        )

                        Text(

                            text = item.second,

                            modifier = Modifier.padding(12.dp),

                            fontWeight = FontWeight.Bold,

                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun PriceCalculator() {

    var materialCost by remember {
        mutableStateOf("")
    }

    var suggestedPrice by remember {
        mutableStateOf("")
    }

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                Color.White,
                RoundedCornerShape(24.dp)
            )
            .padding(16.dp)
    ) {

        Text(
            "💰 Price Calculator",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(

            value = materialCost,

            onValueChange = {

                materialCost = it

                val cost =
                    it.toIntOrNull() ?: 0

                suggestedPrice =
                    "₹ ${(cost * 2.5).toInt()}"
            },

            label = {
                Text("Silk/Cotton Cost")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            "Suggested Retail Price: $suggestedPrice",
            color = Color(0xFFD84315),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
    }
}

@Composable
fun WeaverStorySection() {

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                Color.White,
                RoundedCornerShape(24.dp)
            )
            .padding(18.dp)
    ) {

        Text(
            "🧵 Weaver’s Story",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            "Ilkal and Molakalmuru sarees are part of Karnataka’s rich handloom heritage. Every saree is handcrafted with traditional weaving skills while adapting to modern city fashion trends."
        )
    }
}

@Composable
fun SareeUploadSection() {

    val context =
        LocalContext.current

    val firestore =
        FirebaseFirestore.getInstance()

    var sareeName by remember {
        mutableStateOf("")
    }

    var weaverName by remember {
        mutableStateOf("")
    }

    var price by remember {
        mutableStateOf("")
    }

    var story by remember {
        mutableStateOf("")
    }

    var selectedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val galleryLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.GetContent()
        ) { uri: Uri? ->

            selectedImageUri = uri
        }

    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.TakePicturePreview()
        ) { bitmap: Bitmap? ->

            bitmap?.let {

                val path =
                    MediaStore.Images.Media.insertImage(
                        context.contentResolver,
                        it,
                        "CapturedImage",
                        null
                    )

                selectedImageUri =
                    Uri.parse(path)
            }
        }

    Column(

        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(
                Color.White,
                RoundedCornerShape(24.dp)
            )
            .padding(16.dp)
    ) {

        Text(
            "📸 Loom Gallery Upload",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = sareeName,
            onValueChange = {
                sareeName = it
            },
            label = {
                Text("Saree Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = weaverName,
            onValueChange = {
                weaverName = it
            },
            label = {
                Text("Weaver Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = price,
            onValueChange = {
                price = it
            },
            label = {
                Text("Retail Price ₹")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = story,
            onValueChange = {
                story = it
            },
            label = {
                Text("Weaver Story")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                galleryLauncher.launch("image/*")
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor =
                    Color(0xFF00897B)
            )
        ) {

            Text("Upload From Gallery")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(

            onClick = {

                cameraLauncher.launch(null)
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor =
                    Color(0xFF7B1FA2)
            )
        ) {

            Text("Capture From Camera")
        }

        Spacer(modifier = Modifier.height(16.dp))

        selectedImageUri?.let { uri ->

            AsyncImage(

                model = uri,

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(
                        RoundedCornerShape(24.dp)
                    ),

                contentScale =
                    ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                val sareeData = hashMapOf(

                    "sareeName" to sareeName,
                    "weaverName" to weaverName,
                    "price" to price,
                    "story" to story,
                    "imageUri" to selectedImageUri.toString()
                )

                firestore.collection("loom_gallery")
                    .add(sareeData)
                    .addOnSuccessListener {

                        Toast.makeText(
                            context,
                            "Uploaded Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                        sareeName = ""
                        weaverName = ""
                        price = ""
                        story = ""
                        selectedImageUri = null
                    }
            },

            modifier = Modifier.fillMaxWidth(),

            colors = ButtonDefaults.buttonColors(
                containerColor =
                    Color(0xFFD84315)
            )
        ) {

            Text("Upload Saree")
        }
    }
}

@Composable
fun SareeCard(
    item: SareeItem
) {

    val context =
        LocalContext.current

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 16.dp,
                vertical = 10.dp
            ),

        shape = RoundedCornerShape(24.dp)
    ) {

        Column {

            AsyncImage(

                model = item.imageUri,

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp),

                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    item.sareeName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    "By ${item.weaverName}"
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    "₹ ${item.price}",
                    color = Color(0xFFD84315),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    item.story
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(

                    onClick = {

                        val intent = Intent(

                            Intent.ACTION_VIEW,

                            Uri.parse(
                                "https://wa.me/919999999999?text=I%20am%20interested%20in%20${item.sareeName}"
                            )
                        )

                        context.startActivity(intent)
                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            Color(0xFF25D366)
                    )
                ) {

                    Text(
                        "Inquire Via WhatsApp"
                    )
                }
            }
        }
    }
}