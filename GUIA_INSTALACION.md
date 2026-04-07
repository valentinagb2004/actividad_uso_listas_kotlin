# 🚀 Guía Rápida de Instalación y Configuración

## 📋 Pre-requisitos

- Android Studio (última versión recomendada)
- JDK 11 o superior
- SDK de Android 24 o superior

## 📁 Estructura de Carpetas para Android Studio

Coloca los archivos en la siguiente estructura:

```
tu-proyecto/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/ejemplo/gestionproductos/
│   │       │   ├── MainActivity.kt
│   │       │   ├── RegistroActivity.kt
│   │       │   ├── ConsultaActivity.kt
│   │       │   ├── DetalleProductoActivity.kt
│   │       │   ├── Producto.kt
│   │       │   └── ProductoRepository.kt
│   │       │
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   │   ├── ic_tecnologia.xml
│   │       │   │   ├── ic_ropa.xml
│   │       │   │   ├── ic_alimentos.xml
│   │       │   │   └── ic_hogar.xml
│   │       │   │
│   │       │   └── values/
│   │       │       └── strings.xml
│   │       │
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle.kts
│
└── build.gradle.kts
```

## ⚙️ Configuración del build.gradle.kts (Module: app)

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.ejemplo.gestionproductos"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.ejemplo.gestionproductos"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.0"
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    
    // Jetpack Compose
    implementation(platform("androidx.compose:compose-bom:2023.10.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.8.1")
    
    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    
    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
}
```

## 🔧 Pasos de Instalación

### 1. Crear Nuevo Proyecto en Android Studio

```
File → New → New Project
→ Seleccionar "Empty Activity" con Jetpack Compose
→ Name: GestionProductos
→ Package name: com.ejemplo.gestionproductos
→ Language: Kotlin
→ Minimum SDK: API 24
→ Build configuration language: Kotlin DSL
```

### 2. Copiar Archivos Kotlin

Copia todos los archivos `.kt` a:
```
app/src/main/java/com/ejemplo/gestionproductos/
```

### 3. Copiar Recursos Drawable

Copia los archivos `.xml` de iconos a:
```
app/src/main/res/drawable/
```

### 4. Actualizar AndroidManifest.xml

Reemplaza el contenido con el AndroidManifest.xml proporcionado.

### 5. Actualizar build.gradle.kts

Agrega las dependencias de Jetpack Compose según lo indicado arriba.

### 6. Sincronizar Proyecto

```
File → Sync Project with Gradle Files
```

### 7. Ejecutar la Aplicación

```
Run → Run 'app'
```

## 🎨 Personalización de Iconos

Si deseas usar iconos personalizados:

### Opción 1: Vector Drawables (Recomendado)

Los archivos `.xml` ya proporcionados son vector drawables que puedes editar:

1. Abre el archivo en Android Studio
2. Usa el editor visual: `View → Tool Windows → Resource Manager`
3. O edita el código XML directamente

### Opción 2: Imágenes PNG

1. Crea imágenes PNG de 48x48dp
2. Colócalas en `res/drawable/`
3. Nombrarlas:
   - `ic_tecnologia.png`
   - `ic_ropa.png`
   - `ic_alimentos.png`
   - `ic_hogar.png`

### Opción 3: Material Icons

Usa iconos de Material Design:

```
Click derecho en drawable → New → Vector Asset
→ Seleccionar "Clip Art"
→ Buscar y seleccionar icono
→ Cambiar nombre a ic_tecnologia, etc.
```

## 🐛 Solución de Problemas Comunes

### Error: "R cannot be resolved"

**Solución:**
```
Build → Clean Project
Build → Rebuild Project
```

### Error: "Unresolved reference: R"

**Solución:**
1. Verifica que los archivos drawable existan
2. Asegúrate que el package name sea correcto
3. Invalida caché: `File → Invalidate Caches / Restart`

### Error de compilación con Compose

**Solución:**
Verifica versiones en build.gradle.kts:
```kotlin
composeOptions {
    kotlinCompilerExtensionVersion = "1.5.0"
}
```

### Aplicación no inicia

**Solución:**
1. Verifica AndroidManifest.xml
2. Asegúrate que MainActivity tenga el intent-filter correcto
3. Revisa Logcat para errores específicos

## 📱 Prueba la Aplicación

### Test Básico:

1. ✅ Abrir app → Ver pantalla principal
2. ✅ Presionar "Registrar Producto"
3. ✅ Completar formulario con:
   - Nombre: "Laptop HP"
   - Precio: "2500000"
   - Tipo: "Tecnología"
4. ✅ Presionar "REGISTRAR PRODUCTO"
5. ✅ Volver a pantalla principal
6. ✅ Presionar "Ver Productos"
7. ✅ Ver el producto en la lista
8. ✅ Tocar el card del producto
9. ✅ Ver detalles completos

### Test de Validación:

1. ❌ Intentar registrar sin nombre → Debe mostrar error
2. ❌ Intentar registrar con precio 0 → Debe mostrar error
3. ✅ Registrar varios productos de diferentes tipos
4. ✅ Verificar que el contador se actualiza

## 📊 Verificación de Criterios

| Criterio | Verificación |
|----------|-------------|
| Navegación | Presionar todos los botones funciona |
| Registro | Formulario guarda datos correctamente |
| Lista | LazyColumn muestra todos los productos |
| Detalle | Click en producto muestra información |
| Validación | Campos vacíos muestran error |
| UI | Cards se ven con elevation y diseño |

## 🔄 Agregar ViewModel (Opcional)

Si quieres implementar el reto adicional:

### 1. Agregar dependencia:

```kotlin
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")
```

### 2. Crear ProductoViewModel.kt:

```kotlin
class ProductoViewModel : ViewModel() {
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos
    
    fun cargarProductos() {
        _productos.value = ProductoRepository.obtenerProductos()
    }
    
    fun agregarProducto(producto: Producto) {
        ProductoRepository.agregarProducto(producto)
        cargarProductos()
    }
}
```

### 3. Usar en @Composable:

```kotlin
@Composable
fun PantallaConsulta(viewModel: ProductoViewModel = viewModel()) {
    val productos by viewModel.productos.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.cargarProductos()
    }
    // ... resto del código
}
```

## 📞 Soporte

Si encuentras errores:

1. Revisa Logcat en Android Studio
2. Verifica que todos los archivos estén en las carpetas correctas
3. Asegúrate que el package name coincida en todos los archivos
4. Consulta el README_SOLUCION.md para más detalles

## ✅ Checklist Final

- [ ] Proyecto creado en Android Studio
- [ ] Todos los archivos .kt copiados
- [ ] Iconos drawable agregados
- [ ] AndroidManifest.xml actualizado
- [ ] build.gradle.kts configurado
- [ ] Proyecto sincronizado sin errores
- [ ] App ejecuta correctamente
- [ ] Registro de productos funciona
- [ ] Lista muestra productos
- [ ] Navegación entre pantallas opera
- [ ] Detalle de producto se visualiza

---

**¡Listo!** Tu aplicación de Gestión de Productos debe estar funcionando. 🎉

