package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { ArtSpaceApp() } }
    }
}

private val obras = listOf(
    Triple("Tralalero Tralala", "Felipe", R.drawable.tralalerotralala),
    Triple("Tuntun Sahur", "Jorge", R.drawable.tuntunsahur),
    Triple("Valerina Capuccina", "Fran&José", R.drawable.valerinacapuccina)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtSpaceApp() {
    var index by remember { mutableStateOf(0) }
    val (titulo, autor, imagen) = obras[index]


    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val isTablet = screenWidthDp >= 600   // umbral simple para tablet

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("ArtSpace") }) },
        bottomBar = {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FilledTonalButton(
                    onClick = { if (index > 0) index-- },
                    enabled = index > 0
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Anterior")
                }
                FilledTonalButton(
                    onClick = { if (index < obras.size - 1) index++ },
                    enabled = index < obras.size - 1
                ) {
                    Text("Siguiente")
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Imagen
            val imageWidth: Dp = if (isTablet) screenWidthDp.dp * 0.5f else Dp.Unspecified
            Image(
                painter = painterResource(id = imagen),
                contentDescription = titulo,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .widthIn(max = imageWidth)
                    .fillMaxWidth(if (isTablet) 0.5f else 1f)
                    .aspectRatio(3f / 4f)
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(Modifier.height(16.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(titulo, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("por $autor", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Preview(showSystemUi = true, widthDp = 411, heightDp = 891)
@Composable
fun PreviewPhone() {
    MaterialTheme { ArtSpaceApp() }
}

@Preview(showSystemUi = true, widthDp = 800, heightDp = 1280)
@Composable
fun PreviewTablet() {
    MaterialTheme { ArtSpaceApp() }
}
