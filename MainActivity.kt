package com.java2bedrock.app

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Transform
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF090909)
private val Panel = Color(0xFF171717)
private val Red = Color(0xFFE32636)
private val Muted = Color(0xFF777777)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Java2BedrockScreen() }
    }
}

@Composable
fun Java2BedrockScreen() {
    var selectedName by remember { mutableStateOf<String?>(null) }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var status by remember { mutableStateOf("SELECIONE UM MOD JAVA PARA COMEÇAR") }
    var showInfo by remember { mutableStateOf(false) }

    val filePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedUri = uri
            selectedName = uri.lastPathSegment?.substringAfterLast('/') ?: "Arquivo selecionado"
            status = "ARQUIVO SELECIONADO — PRONTO PARA ANÁLISE"
        }
    }

    val notificationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= 33) {
            notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Red, background = Black, surface = Panel,
        onPrimary = Color.White, onBackground = Color.White, onSurface = Color.White
    )) {
        Box(
            modifier = Modifier.fillMaxSize().background(Black).padding(22.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text("JAVA", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Black, letterSpacing = 5.sp)
                Text("2", color = Red, fontSize = 56.sp, fontWeight = FontWeight.Black)
                Text("BEDROCK", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 3.sp)
                Text("JAVA MODS • BEDROCK ADD-ONS", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)

                Card(
                    colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("MOD SELECIONADO", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text(selectedName ?: "Nenhum arquivo escolhido", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("Formato inicial: .JAR", color = Muted, fontSize = 12.sp)
                        Button(
                            onClick = { filePicker.launch(arrayOf("application/java-archive", "application/octet-stream", "*/*")) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF292929)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.FolderOpen, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("ESCOLHER MOD JAVA")
                        }
                    }
                }

                Button(
                    onClick = { showInfo = true },
                    enabled = selectedUri != null,
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Red,
                        disabledContainerColor = Color(0xFF383838),
                        disabledContentColor = Muted
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Default.Transform, contentDescription = null)
                    Spacer(Modifier.width(10.dp))
                    Text("CONVERTER PARA BEDROCK", fontWeight = FontWeight.Black)
                }

                Text(status, color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center, letterSpacing = 1.sp)
                Text("MOD INICIAL: ALIEN EVOLUTION", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Protótipo inicial • o mecanismo real de conversão ainda será desenvolvido",
                    color = Muted, fontSize = 10.sp, textAlign = TextAlign.Center
                )
            }
        }

        if (showInfo) {
            AlertDialog(
                onDismissRequest = { showInfo = false },
                title = { Text("Análise necessária") },
                text = {
                    Text(
                        "O arquivo foi selecionado, mas um mod Java (.jar) não pode ser convertido automaticamente em um add-on Bedrock. " +
                        "O Alien Evolution depende de código e bibliotecas do Java. A próxima etapa é criar uma implementação Bedrock própria " +
                        "com comportamentos, modelos e recursos equivalentes."
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showInfo = false; status = "AGUARDANDO MOTOR DE CONVERSÃO" }) {
                        Text("ENTENDI", color = Red)
                    }
                },
                containerColor = Panel,
                titleContentColor = Color.White,
                textContentColor = Color.LightGray
            )
        }
    }
}
