package com.example.practica_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaPerfil()
                }
            }
        }
    }
}

@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FotoPerfil()

        Spacer(modifier = Modifier.height(12.dp))


        Text(
            text = "Sergio Alberto Vazquez",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D6EFD)
        )

        Spacer(modifier = Modifier.height(12.dp))

        CampoEstado()

        Spacer(modifier = Modifier.height(12.dp))

        ContadorMeGusta()

        Spacer(modifier = Modifier.height(16.dp))


        ListaMaterias(modifier = Modifier.weight(1f))
    }
}

@Composable
fun FotoPerfil() {
    Image(
        painter = painterResource(id = R.drawable.perfil),
        contentDescription = "Foto de perfil del estudiante",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
    )
}

@Composable
fun CampoEstado() {
    var estado by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = estado,
            onValueChange = { estado = it },
            label = { Text("Escribe tu comentario o estado") },
            modifier = Modifier.fillMaxWidth()
        )
        if (estado.isNotBlank()) {
            Text(
                text = "Estado actual: $estado",
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun ContadorMeGusta() {
    var meGusta by remember { mutableStateOf(0) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Me gusta: $meGusta",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { meGusta++ }) {
                Text("Me gusta")
            }
            OutlinedButton(onClick = { meGusta = 0 }) {
                Text("Reiniciar")
            }
        }
    }
}

@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = descripcion)
        }
    }
}

@Composable
fun ListaMaterias(modifier: Modifier = Modifier) {
    val materias = listOf(
        "Programación",
        "Bases de datos",
        "Redes",
        "Matemáticas",
        "Inglés",
        "Desarrollo Móvil",
        "Estructuras de Datos",
        "Sistemas Operativos",
        "Ingeniería de Software",
        "Inteligencia Artificial"
    )

    LazyColumn(modifier = modifier.fillMaxWidth()) {
        items(materias) { materia ->
            TarjetaInfo(
                titulo = materia,
                descripcion = "Materia / interés del semestre"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPerfilPreview() {
    MaterialTheme {
        PantallaPerfil()
    }
}