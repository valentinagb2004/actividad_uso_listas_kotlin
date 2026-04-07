import java.io.Serializable

/**
 * Data class que representa un producto
 * Implementa Serializable para poder enviar el objeto mediante Intent
 */
data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: TipoProducto,
    val imagen: Int // Resource ID de la imagen
) : Serializable

/**
 * Enum que define los tipos de productos disponibles
 */
enum class TipoProducto(val nombreTipo: String, val iconoRes: Int) {
    TECNOLOGIA("Tecnología", R.drawable.ic_tecnologia),
    ROPA("Ropa", R.drawable.ic_ropa),
    ALIMENTOS("Alimentos", R.drawable.ic_alimentos),
    HOGAR("Hogar", R.drawable.ic_hogar);
    
    companion object {
        fun fromString(tipo: String): TipoProducto {
            return values().find { it.nombreTipo == tipo } ?: TECNOLOGIA
        }
    }
}
