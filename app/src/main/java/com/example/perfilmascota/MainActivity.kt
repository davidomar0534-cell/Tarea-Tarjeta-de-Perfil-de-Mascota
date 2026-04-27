package com.example.perfilmascota

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.perfilmascota.ui.theme.PerfilMascotaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PerfilMascotaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PetCard(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PetCard(modifier: Modifier = Modifier) {

    Box(modifier = modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.mascota), // tu imagen en res/drawable/
            contentDescription = "Foto de la mascota",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {


            Text(
                text = "Gatito",
                fontSize = 50.sp,
                color = Color(0xFF673AB7)
            )

            Text(
                text = "Blanquita, 1 año.\nJuguetón y muy cariñoso.",
                fontSize = 20.sp,
                color = Color.White,
                lineHeight = 22.sp
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PetCardPreview() {
    PerfilMascotaTheme {
        PetCard()
    }
}