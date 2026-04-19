package com.example.estoqueclerol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

// Classe principal que inicia a interface do aplicativo
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Define o tema e chama a tela principal de estoque
            MaterialTheme {
                EstoqueScreen()
            }
        }
    }
}

@Composable
fun EstoqueScreen() {
    // Fundo da tela ocupando todo o espaço disponível
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Título personalizado para a Clerol Moda
            Text(
                text = "Clerol Moda - Estoque", 
                style = MaterialTheme.typography.headlineMedium, 
                color = Color(0xFF6200EE)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Listagem de produtos (Exemplos reais para o projeto de extensão)
            ItemEstoque("Vestido Longo Floral", "G", "01 un")
            ItemEstoque("Blusa Crepe Rosa", "M", "10 un")
            ItemEstoque("Calça Pantalona Preta", "42", "02 un")
            ItemEstoque("T-shirt Básica Branca", "P", "Esgotado")
            
            Spacer(modifier = Modifier.weight(1f)) // Empurra o botão para o final da tela
            
            // Botão de ação principal
            Button(
                onClick = { /* Simulação de cadastro */ }, 
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
            ) {
                Text("Cadastrar Nova Peça", color = Color.White)
            }
        }
    }
}

@Composable
fun ItemEstoque(nome: String, tam: String, qtd: String) {
    // Card para organizar as informações de cada peça
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "👗 $nome ($tam)", style = MaterialTheme.typography.bodyLarge)
            
            // Lógica visual: se estiver esgotado, o texto fica vermelho
            Text(
                text = qtd, 
                style = MaterialTheme.typography.bodyMedium,
                color = if (qtd == "Esgotado") Color.Red else Color.DarkGray
            )
        }
    }
}

// Permite visualizar o layout no Android Studio sem precisar de um emulador
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MaterialTheme {
        EstoqueScreen()
    }
}
