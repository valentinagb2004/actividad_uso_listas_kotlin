�� 

Actividad uso de Listas 

En esta actividad vamos a construir una pequeña aplicación con dos funcionalidades principales: registrar productos y luego consultarlos en una lista. La idea es simular un flujo básico donde el usuario ingresa información y luego puede visualizarla dentro de la misma app. 

La aplicación debe iniciar con una pantalla principal que tenga dos botones: uno para ir al registro de productos y otro para ver la lista de productos registrados. Cada botón debe navegar a su respectiva pantalla usando Intent . 

En la pantalla de registro se debe construir un formulario donde el usuario pueda ingresar el nombre del producto, el precio y seleccionar el tipo de producto, dependiendo de esto la foto o imagen. Se deben manejar al menos cuatro tipos, por ejemplo: tecnología, ropa, alimentos y hogar. Al presionar el botón de registrar, el producto debe agregarse a una lista en memoria y los campos deben limpiarse. 

En la pantalla de consulta se debe mostrar la lista de productos utilizando LazyColumn . Cada elemento debe mostrar la información básica del producto (foto, nombre, precio y tipo), y se recomienda usar Card para mejorar la presentación visual. 

La información se manejará de forma local, es decir, no es necesario usar base de datos. Tampoco es obligatorio usar ViewModel, pueden manejar la lista directamente en memoria; sin embargo, queda como reto adicional implementarlo usando ViewModel para una mejor gestión del estado. 

El objetivo de esta actividad es que el estudiante conecte navegación, formularios y listas en un mismo flujo, entendiendo cómo se construye una interacción básica dentro de una aplicación real y como primer paso antes de la persistencia. 

Criterios de evaluación 

navegación correcta entre pantallas 

registro funcional de productos 

visualización correcta en la lista 

organización del código 

Instructor: Cristian David Henao Hoyos 

Actividad uso de Listas 1