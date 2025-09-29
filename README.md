# BookSmart – Evaluación Unidad 1

Proyecto Kotlin desarrollado para la evaluación de la Unidad 1 del curso *Desarrollo de Aplicaciones Móviles*. Simula el flujo de préstamo de libros físicos y digitales, integrando herencia, corrutinas, validaciones, manejo de errores y funciones modulares.

---

## Funcionalidades principales

- Catálogo de libros con distinción entre físicos y digitales
- Validación de selección de libros prestables
- Simulación de entrega con corrutinas (`delay`)
- Cálculo de subtotal, descuento y multa con manejo de errores (`try-catch`)
- Presentación clara del resumen final
- Modularización de funciones para selección, tipo de usuario y días de retraso

---

## Indicadores evaluados

| Indicador | Implementación |
|-----------|----------------|
| IE 1.1.1 – Tipos de datos | Uso de `Int`, `Double`, `String`, `Boolean`, `List` |
| IE 1.1.2 – Operadores aritméticos | Cálculo de subtotal, descuento, multa |
| IE 1.1.3 – Condicionales | Validación de entradas, tipo de usuario, préstamo |
| IE 1.2.1 – Funciones modulares | `solicitarLibros()`, `solicitarTipoUsuario()` |
| IE 1.2.2 – Colecciones | Listas de catálogo, préstamos, selección |
| IE 1.2.3 – Funciones de orden superior | `map`, `forEach`, `sumOf`, `mapNotNull` |
| IE 1.2.4 – Iteración y presentación | Catálogo, resumen, simulación con `forEachIndexed` |
| IE 1.3.1 – Herencia | `LibroFisico` y `LibroDigital` heredan de `Libro` |
| IE 1.3.2 – Polimorfismo | `precioFinal()` sobrescrito |
| IE 1.3.3 – Corrutinas | `suspend fun main()`, `delay()` |
| IE 1.3.4 – Manejo de errores | `try-catch` en subtotal, descuento, multa |

---

## 🛠️ Estructura del proyecto

BookSmart_Eva_1/ ├── app/ │ └── src/ │ └── main/ │ └── kotlin/ │ ├── Main.kt │ ├── libro.kt │ ├── prestamo.kt │ └── gestorPrestamos.kt └── utils/

Código

---

## Ejecución

Este proyecto se ejecuta en **IntelliJ IDEA 2025.2** con **JDK 21** y **Kotlin 2.2.0**.  
Para simular el flujo completo, simplemente corre `Main.kt`.

---

## Estado del proyecto

✔️ Cumple con todos los indicadores de la guía  
✔️ Modularizado y validado  
✔️ Listo para entrega y presentación

---

El archivo `Main.kt` contiene una función `main()` ejecutable que llama a `ejecutarPrograma()` usando `runBlocking`. Esto permite mantener la lógica asincrónica con corutinas (`delay()`) sin perder compatibilidad con IntelliJ IDEA.
