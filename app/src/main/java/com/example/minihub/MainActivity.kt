package com.example.minihub

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random


enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var telaAtual by remember { mutableStateOf(Tela.MENU) }
            when (telaAtual) {
                Tela.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
            }
        }
    }
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)) // Fundo cinza azulado claro
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )
        Spacer(modifier = Modifier.height(32.dp))
// Botão para o App 1
        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }
        Spacer(modifier = Modifier.height(12.dp))
// Botão para o App 2
        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("2. Conversor de Temperatura")
        }
        Spacer(modifier = Modifier.height(12.dp))
// Botão para o App 3
        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("3. Dado Virtual")
        }
    }
}
@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Contador de Cliques", fontSize = 20.sp, fontWeight =
            FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Cliques: $cliques", fontSize = 36.sp, color = Color(0xFF3B82F6))
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }
        Spacer(modifier = Modifier.height(48.dp))
// Botão de navegação reversa
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaConversor(onVoltar: () -> Unit){
    var celsius by remember { mutableStateOf(0)}
    var tituloApp by remember { mutableStateOf("Valor em celsius") }
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa a tela inteira
            .background(Color(0xFFF0FDF4))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = tituloApp, // Lê a variável reativa
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF166534)
        )
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = celsius.toString(),
            onValueChange = {novoTexto -> celsius = novoTexto.toInt() },
            label = {Text("Nome da sua próxima trilha...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.9f)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                if (celsius.toString().isBlank()) {
                    Toast.makeText(context, "Por favor, digite uma trilha!",
                        Toast.LENGTH_SHORT).show()
                } else {
                    var fah = (celsius * 1.8) + 32
                    tituloApp = "Valor em Fahrenheit: $fah!"
                    Toast.makeText(context, "$celsius em Fahrenheit $fah",
                        Toast.LENGTH_LONG).show()
                    celsius = 0
                }
            }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF166534)
            )
        ){
            Text("Calcular valor", color = Color.White)
        }
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaDado(onVoltar: () -> Unit) {
    var valor by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Rolador de dados", fontSize = 20.sp, fontWeight =
            FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Resultado: $valor", fontSize = 36.sp, color = Color(0xFF3B82F6))
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            valor = Random.nextInt(1, 6)
        }
        ) {
            Text("Rolar")
        }
        Spacer(modifier = Modifier.height(48.dp))
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}