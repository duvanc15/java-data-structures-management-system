# Java Data Structures Management System

Aplicación de escritorio desarrollada en **Java 21** para demostrar la implementación y transformación de diferentes estructuras de datos a partir de registros con un identificador numérico y una descripción textual.

## Tecnologías

- Java 21
- Maven
- Java Swing
- Programación Orientada a Objetos
- Estructuras de datos
- Manejo de archivos CSV
- JUnit 5 (pruebas unitarias)

## Funcionalidades

1. Cargar registros desde un archivo CSV, con validación línea por línea (si una fila tiene un id inválido o le falta una columna, se reporta cuál y por qué, en vez de romper la carga completa).
2. Convertir los registros a arreglos.
3. Organizar los datos en una matriz.
4. Transformar los registros en una lista enlazada simple, con búsqueda y eliminación por id.
5. Transformar los registros en una lista doblemente enlazada, con recorrido en ambos sentidos, búsqueda y eliminación.
6. Transformar los registros en una lista circular, con búsqueda por id.
7. Construir un árbol binario de búsqueda usando los identificadores, con búsqueda y cálculo de altura.
8. Mostrar recorridos Inorden, Preorden y Postorden.
9. Consultar el contenido de cada estructura desde una interfaz gráfica.

## Pruebas

El proyecto incluye pruebas unitarias con JUnit 5 para cada estructura de datos: casos con lista/árbol vacíos, inserción y eliminación en cabeza/medio/cola, búsquedas exitosas y fallidas, y validación de los recorridos del árbol. Están en `src/test/java`.

```bash
mvn test
```

## Estructuras de datos y su complejidad

Cada estructura resuelve el mismo problema (guardar y consultar una colección de `Registro`) con ventajas y costos distintos. Un resumen de por qué existe cada una en el proyecto:

| Estructura | Insertar | Buscar | Particularidad |
|---|---|---|---|
| Lista simple | O(n) | O(n) | La más básica: cada nodo solo conoce al siguiente. |
| Lista doble | O(1) al final | O(n) | Guarda también el nodo anterior; se puede recorrer en ambos sentidos y eliminar es más directo. |
| Lista circular | O(1) al final | O(n) | El último nodo apunta de vuelta al primero; hay que tener cuidado de no recorrerla en bucle infinito. |
| Árbol binario de búsqueda | O(log n)* | O(log n)* | Ordena por id, así que descarta la mitad del árbol en cada paso. *Solo si queda balanceado — si se insertan ids ya ordenados, degenera en una lista. |

Las clases (`ListaSimple.java`, `ListaDoble.java`, etc.) tienen comentarios explicando el porqué de cada decisión de implementación, no solo el qué.

## Formato del archivo de entrada

El archivo CSV debe contener dos columnas:

```text
id,descripcion
101,Servidor principal
205,Router de borde
150,Switch administrable
320,Punto de acceso
110,Base de datos
```

La descripción puede contener varias palabras.

## Estructura del proyecto

```text
src/main/java/com/duvan/structures/
├── ArbolBinarioBusqueda.java
├── ListaCircular.java
├── ListaDoble.java
├── ListaSimple.java
├── Main.java
├── Nodo.java
├── NodoArbol.java
├── Registro.java
└── Aplicacion.java
src/test/java/com/duvan/structures/
├── ArbolBinarioBusquedaTest.java
├── ListaCircularTest.java
├── ListaDobleTest.java
├── ListaSimpleTest.java
└── RegistroTest.java
```

## Ejecución

Requisitos:

- JDK 21 o superior
- Maven 3.9+

Desde la carpeta del proyecto:

```bash
mvn clean package
java -jar target/java-data-structures-management-system-1.0.0.jar
```

También puede abrirse como proyecto Maven desde NetBeans, IntelliJ IDEA o VS Code.

## Enfoque académico

El proyecto busca evidenciar conceptos de estructuras de datos y algoritmos mediante transformaciones entre representaciones: archivo → arreglos → matriz → listas enlazadas → árbol binario de búsqueda.

## Autor

**Duván** — [github.com/duvanc15](https://github.com/duvanc15)
