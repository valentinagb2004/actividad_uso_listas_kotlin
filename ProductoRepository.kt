/**
 * Objeto singleton que maneja la lista de productos en memoria
 * Actúa como repositorio central para toda la aplicación
 */
object ProductoRepository {
    private val listaProductos = mutableListOf<Producto>()
    
    /**
     * Agrega un nuevo producto a la lista
     */
    fun agregarProducto(producto: Producto) {
        listaProductos.add(producto)
    }
    
    /**
     * Obtiene la lista completa de productos
     */
    fun obtenerProductos(): List<Producto> {
        return listaProductos.toList()
    }
    
    /**
     * Limpia todos los productos (útil para testing)
     */
    fun limpiarProductos() {
        listaProductos.clear()
    }
    
    /**
     * Obtiene la cantidad de productos registrados
     */
    fun cantidadProductos(): Int {
        return listaProductos.size
    }
}
