# Actividad: Gestión de Productos con Listas en Kotlin

![Kotlin](https://img.shields.io/badge/Kotlin-1.8-purple)
![Android](https://img.shields.io/badge/Android-Jetpack%20Compose-green)
![Status](https://img.shields.io/badge/Status-Completo-success)

## 📋 Descripción

Aplicación Android desarrollada en Kotlin con Jetpack Compose que implementa un sistema completo de gestión de productos. La aplicación permite **registrar** y **consultar** productos mediante una interfaz moderna e intuitiva.

### Características Principales

✅ **Navegación entre pantallas** usando Intent  
✅ **Registro de productos** con formulario completo  
✅ **Lista dinámica** con LazyColumn  
✅ **Cards** para presentación visual atractiva  
✅ **Cuatro categorías** de productos (Tecnología, Ropa, Alimentos, Hogar)  
✅ **Detalle de productos** con información completa  
✅ **Gestión en memoria** sin base de datos  

## 🏗️ Estructura del Proyecto

```
actividad_uso_listas_kotlin/
│
├── Producto.kt                    # Data class y enum de tipos
├── ProductoRepository.kt          # Gestión de datos en memoria
├── MainActivity.kt                # Pantalla principal con navegación
├── RegistroActivity.kt            # Formulario de registro
├── ConsultaActivity.kt            # Lista de productos
├── DetalleProductoActivity.kt     # Detalle individual
└── AndroidManifest.xml            # Configuración de activities
```

## 📱 Pantallas

### 1. MainActivity (Pantalla Principal)
- Dos botones principales:
  - **Registrar Producto**: Navega a RegistroActivity
  - **Ver Productos**: Navega a ConsultaActivity
- Contador de productos registrados
- Diseño Material Design 3

### 2. RegistroActivity (Registro de Productos)
**Formulario con:**
- Campo de texto para nombre del producto
- Campo numérico para precio (con símbolo $)
- Menú desplegable para seleccionar tipo:
  - 🖥️ Tecnología
  - 👔 Ropa
  - 🍎 Alimentos
  - 🏠 Hogar
- Vista previa de la imagen según tipo seleccionado
- Validación de campos
- Botón de registro
- Los campos se limpian automáticamente después de registrar

### 3. ConsultaActivity (Lista de Productos)
- Lista dinámica con **LazyColumn**
- Cada producto se muestra en un **Card** con:
  - Imagen del tipo de producto
  - Nombre del producto
  - Precio formateado (COP)
  - Chip con categoría
- Card informativo con total de productos
- Mensaje cuando no hay productos registrados
- Click en card para ver detalle

### 4. DetalleProductoActivity (Detalle del Producto)
- Recibe el producto mediante **Intent** (Serializable)
- Muestra:
  - Imagen grande del producto
  - Nombre completo
  - Precio destacado
  - Categoría con icono
- Botón de navegación hacia atrás
- Compatible con Android 13+ (Tiramisu)

## 🔧 Implementación Técnica

### Data Class Producto
```kotlin
data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: TipoProducto,
    val imagen: Int
) : Serializable
```

### Enum TipoProducto
```kotlin
enum class TipoProducto(val nombreTipo: String, val iconoRes: Int) {
    TECNOLOGIA("Tecnología", R.drawable.ic_tecnologia),
    ROPA("Ropa", R.drawable.ic_ropa),
    ALIMENTOS("Alimentos", R.drawable.ic_alimentos),
    HOGAR("Hogar", R.drawable.ic_hogar)
}
```

### ProductoRepository (Singleton)
```kotlin
object ProductoRepository {
    private val listaProductos = mutableListOf<Producto>()
    
    fun agregarProducto(producto: Producto)
    fun obtenerProductos(): List<Producto>
    fun cantidadProductos(): Int
}
```

## 📦 Dependencias Necesarias

En `build.gradle.kts` (Module):

```kotlin
dependencies {
    // Jetpack Compose
    implementation("androidx.compose.ui:ui:1.5.0")
    implementation("androidx.compose.material3:material3:1.1.1")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.0")
    implementation("androidx.activity:activity-compose:1.7.2")
    
    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
}
```

## 🎨 Recursos Necesarios

### Imágenes (Drawable)
Debes crear o agregar las siguientes imágenes en `res/drawable/`:

- `ic_tecnologia.png` o `.xml` - Icono de tecnología (🖥️)
- `ic_ropa.png` o `.xml` - Icono de ropa (👔)
- `ic_alimentos.png` o `.xml` - Icono de alimentos (🍎)
- `ic_hogar.png` o `.xml` - Icono de hogar (🏠)

**Ejemplo de Vector Drawable** (`ic_tecnologia.xml`):
```xml
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="#FF6200EE"
        android:pathData="M20,18c1.1,0 1.99,-0.9 1.99,-2L22,6c0,-1.1 -0.9,-2 -2,-2H4c-1.1,0 -2,0.9 -2,2v10c0,1.1 0.9,2 2,2H0v2h24v-2h-4zM4,6h16v10H4V6z"/>
</vector>
```

## ⚙️ Configuración AndroidManifest.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="Gestión de Productos"
        android:theme="@style/Theme.AppCompat">
        
        <!-- Actividad principal -->
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:theme="@style/Theme.AppCompat">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
        
        <!-- Actividad de registro -->
        <activity
            android:name=".RegistroActivity"
            android:exported="false"
            android:theme="@style/Theme.AppCompat" />
        
        <!-- Actividad de consulta -->
        <activity
            android:name=".ConsultaActivity"
            android:exported="false"
            android:theme="@style/Theme.AppCompat" />
        
        <!-- Actividad de detalle -->
        <activity
            android:name=".DetalleProductoActivity"
            android:exported="false"
            android:theme="@style/Theme.AppCompat" />
            
    </application>

</manifest>
```

## 🚀 Guías de Implementación Aplicadas

### 1. ListasDinamicasJepackGuiaUno.md
- ✅ Uso de `LazyColumn` en ConsultaActivity
- ✅ Data class `Producto` similar a `Persona`
- ✅ `Scaffold` con `TopAppBar` en todas las pantallas
- ✅ Items dinámicos con `items()` lambda

### 2. UsoDeCardsEnListasGuiaDos.md
- ✅ Cards con `elevation` para separación visual
- ✅ `Row` para layout horizontal (imagen + información)
- ✅ Eventos `onClick` en cada Card
- ✅ Tipografía Material Design (`MaterialTheme.typography`)
- ✅ Chip personalizado para categorías

### 3. EnvioDatosCardIntentGuiaTres.md
- ✅ `Serializable` en data class Producto
- ✅ `Intent` con `putExtra` para enviar datos
- ✅ `getSerializableExtra` compatible con Android 13+
- ✅ Pantalla `DetalleProductoActivity` separada
- ✅ Navegación completa entre pantallas

## 📊 Criterios de Evaluación Cumplidos

| Criterio | Estado | Detalles |
|----------|--------|----------|
| Navegación correcta | ✅ | Intent entre MainActivity, RegistroActivity y ConsultaActivity |
| Registro funcional | ✅ | Formulario completo con validación y 4 tipos de productos |
| Visualización correcta | ✅ | LazyColumn + Card con diseño profesional |
| Organización del código | ✅ | Separación en archivos, Repository pattern, código comentado |

## 🎯 Características Adicionales Implementadas

- **Formateo de moneda** en formato colombiano (COP)
- **Validación de campos** antes de registrar
- **Mensajes Toast** informativos
- **Diseño responsivo** con Material Design 3
- **Compatibilidad** con diferentes versiones de Android
- **Navegación fluida** con botón de retroceso
- **Estado vacío** cuando no hay productos

## 🔄 Flujo de Usuario

1. Usuario abre la app → **MainActivity**
2. Presiona "Registrar Producto" → **RegistroActivity**
3. Completa formulario y registra → Producto guardado en memoria
4. Vuelve y presiona "Ver Productos" → **ConsultaActivity**
5. Ve la lista de productos en Cards
6. Toca un producto → **DetalleProductoActivity**
7. Ve información completa del producto

## 💡 Reto Adicional: ViewModel (Opcional)

Para implementar ViewModel:

```kotlin
// ProductoViewModel.kt
class ProductoViewModel : ViewModel() {
    private val _productos = MutableLiveData<List<Producto>>()
    val productos: LiveData<List<Producto>> = _productos
    
    fun agregarProducto(producto: Producto) {
        ProductoRepository.agregarProducto(producto)
        _productos.value = ProductoRepository.obtenerProductos()
    }
    
    fun cargarProductos() {
        _productos.value = ProductoRepository.obtenerProductos()
    }
}
```

## 👨‍🏫 Instructor

**Cristian David Henao Hoyos**

---

## 📝 Notas Finales

- ✨ **Código limpio** y bien documentado
- 🎨 **UI moderna** con Jetpack Compose
- 📱 **Responsive** para diferentes pantallas
- ⚡ **Performante** usando LazyColumn
- 🔒 **Validado** con manejo de errores

**Estado del Proyecto**: ✅ **COMPLETADO**

