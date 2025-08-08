# Proyecto: El Ritual del Brujo Duv Gonzaga

Este programa en Java resuelve un problema inspirado en una historia ficticia donde el Brujo Duv Gonzaga necesita llegar a una aldea a través de caminos llenos de víctimas. El programa construye un grafo dirigido con aldeas y caminos, y calcula dos rutas importantes:

* **El camino más corto** usando el algoritmo de Dijkstra.
* **El camino con más víctimas** usando el algoritmo de Bellman-Ford.

Además, genera una visualización en formato PNG utilizando **Graphviz**, para distinguir visualmente las rutas encontradas.

---

## Requisitos previos

1. Tener instalado **Java 17 o superior**.
2. Tener **Graphviz** instalado localmente en tu PC ([https://graphviz.org/download/](https://graphviz.org/download/)).
3. Agregar Graphviz al **PATH del sistema** para poder usar el comando `dot` desde Java.
4. Cambiar las rutas en el código si es necesario:

   ```java
   String rutaDOT = "C:\\Users\\TuUsuario\\Documentos\\grafo.dot";
   String rutaPNG = "C:\\Users\\TuUsuario\\Documentos\\grafo.png";
   ```

---

##  Cómo usar el programa

1. Ejecuta el programa.
2. Ingresa la entrada estándar como se muestra en los ejemplos siguientes.
3. Se mostrarán los resultados por consola y se generará una imagen `grafo.png` automáticamente.

---

## 📥 Ejemplos de entrada

### Ejemplo 1 - Caminos con víctimas distribuidas

```
7 8
0 1 4 3
0 2 2 0
1 3 5 5
2 3 8 5
2 4 10 1
3 5 2 4
5 6 3 0
4 5 2 4
```

### Ejemplo 2 - Camino con múltiples opciones

```
5 6
0 1 2 2
0 2 4 3
1 3 2 2
2 3 1 4
3 4 3 1
2 4 6 5
```

### Ejemplo 3 - Grafo pequeño sin alternativas

```
3 2
0 1 5 1
1 2 7 2
```

---

## Cómo interpretar la imagen

* **Rojo**: Camino con más víctimas (Bellman-Ford).
* **Azul**: Camino más corto (Dijkstra).
* **Dorado**: Si coinciden ambos caminos.

---

##  Autor

**Luis Miguel García Castaño**

Proyecto realizado para el curso de Lenguajes y Compiladores.
