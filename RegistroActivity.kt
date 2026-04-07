import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

/**
 * Actividad para registrar nuevos productos
 * Contiene un formulario con nombre, precio y tipo de producto
 */
class RegistroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaRegistro()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro() {
    val context = LocalContext.current
    
    // Estados para los campos del formulario
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf(TipoProducto.TECNOLOGIA) }
    var expandedMenu by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Registrar Producto",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .padding(paddingInterno)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Imagen del tipo de producto seleccionado
            Card(
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = tipoSeleccionado.iconoRes),
                        contentDescription = "Icono ${tipoSeleccionado.nombreTipo}",
                        modifier = Modifier.size(80.dp)
                    )
                }
            }
            
            Text(
                text = tipoSeleccionado.nombreTipo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            
            // Campo de texto para el nombre
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true
            )
            
            // Campo de texto para el precio
            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                leadingIcon = { Text("$") }
            )
            
            // Menú desplegable para tipo de producto
            ExposedDropdownMenuBox(
                expanded = expandedMenu,
                onExpandedChange = { expandedMenu = !expandedMenu },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                OutlinedTextField(
                    value = tipoSeleccionado.nombreTipo,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de producto") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedMenu)
                    },
                    colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                
                ExposedDropdownMenu(
                    expanded = expandedMenu,
                    onDismissRequest = { expandedMenu = false }
                ) {
                    TipoProducto.values().forEach { tipo ->
                        DropdownMenuItem(
                            text = { Text(tipo.nombreTipo) },
                            onClick = {
                                tipoSeleccionado = tipo
                                expandedMenu = false
                            },
                            leadingIcon = {
                                Image(
                                    painter = painterResource(id = tipo.iconoRes),
                                    contentDescription = tipo.nombreTipo,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        )
                    }
                }
            }
            
            // Botón de registrar
            Button(
                onClick = {
                    // Validar campos
                    if (nombre.isBlank()) {
                        Toast.makeText(context, "Ingrese el nombre del producto", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    
                    val precioDouble = precio.toDoubleOrNull()
                    if (precioDouble == null || precioDouble <= 0) {
                        Toast.makeText(context, "Ingrese un precio válido", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    
                    // Crear y agregar el producto
                    val nuevoProducto = Producto(
                        nombre = nombre,
                        precio = precioDouble,
                        tipo = tipoSeleccionado,
                        imagen = tipoSeleccionado.iconoRes
                    )
                    
                    ProductoRepository.agregarProducto(nuevoProducto)
                    
                    Toast.makeText(
                        context,
                        "Producto registrado exitosamente",
                        Toast.LENGTH_SHORT
                    ).show()
                    
                    // Limpiar campos
                    nombre = ""
                    precio = ""
                    tipoSeleccionado = TipoProducto.TECNOLOGIA
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "REGISTRAR PRODUCTO",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Información adicional
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Productos registrados: ${ProductoRepository.cantidadProductos()}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
