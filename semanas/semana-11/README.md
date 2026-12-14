# Semana 11: Matrices

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Arreglos de dos dimensiones: filas, columnas y recorridos.

**Parcial 2 · Entrega 2 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-11

## Objetivos

- Declarar, crear y recorrer matrices por filas y por columnas.
- Calcular sumas por fila, por columna y de la diagonal.
- Demostrar lo aprendido en el parcial 2 y en la entrega 2 del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Matrices en la vida real: sillas de cine, hojas de cálculo, imágenes |
| 35 min | int[][] m = new int[f][c]; recorridos anidados |
| 55 min | Laboratorio de matrices |
| 15 min | Repaso para el parcial |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso dirigido: dudas de los temas del corte |
| 90 min | Parcial individual escrito y en computador |
| 15 min | Cierre: qué venía en el parcial y cómo se califica |

## ¿Dónde se usa esto?

- **Hojas de cálculo:** Una hoja de Excel es una matriz: filas y columnas. Las fórmulas que suman filas o columnas son recorridos de matrices.
- **Imágenes digitales:** Una foto es una matriz de píxeles; aplicar un filtro de Instagram es recorrer la matriz y cambiar cada valor.
- **Juegos de tablero:** Triqui, ajedrez, buscaminas y el sudoku se programan con matrices.

## Material de clase

- [Laboratorio: matrices y cadenas](../../material/semana-11/laboratorio-matrices-y-cadenas.pdf) (PDF, 0.3 MB)

## Programa completo en Java: Triqui con una matriz

Juego de triqui (tres en línea) para dos jugadores. El tablero es una matriz char[3][3] que se muestra a la derecha mientras juegas, y el ganador se revisa recorriendo filas, columnas y diagonales.

![Triqui con una matriz](../../java/semana-11/Triqui.png)

Código: [Triqui.java](../../java/semana-11/Triqui.java)

Para ejecutarlo: `java Triqui.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega un jugador computador que elija una casilla libre al azar.
2. Mejora al computador: que gane si puede y que bloquee si el rival está por ganar.
3. Generaliza el tablero a N×N (por ejemplo 4×4, cuatro en línea).
4. Muestra en qué fila, columna o diagonal se ganó.

## Explicación

### Matriz

Arreglo de arreglos. `int[][] m = new int[3][4];` tiene 3 filas y 4 columnas. `m.length` = filas; `m[0].length` = columnas.

### Recorrido por filas

El ciclo externo recorre filas (`i`) y el interno columnas (`j`): `m[i][j]`. Para recorrer por columnas, intercambia los ciclos.

### Diagonales

En una matriz cuadrada, la principal cumple `i == j` y la secundaria `i + j == n - 1`.

### Inicialización directa

`int[][] m = {{1, 2, 3}, {4, 5, 6}};` crea 2 filas y 3 columnas.

## Diagrama: Una matriz de notas 3 × 4

notas[1][2] es la fila 1, columna 2: 3.5.

```mermaid
flowchart TB
  subgraph M["double[][] notas = new double[3][4]"]
    direction TB
    subgraph F0["fila 0: Ana"]
      direction LR
      a0["3.5"] --- a1["4.0"] --- a2["4.2"] --- a3["3.8"]
    end
    subgraph F1["fila 1: Luis"]
      direction LR
      b0["2.8"] --- b1["3.1"] --- b2["3.5"] --- b3["4.0"]
    end
    subgraph F2["fila 2: Sofía"]
      direction LR
      c0["4.8"] --- c1["4.5"] --- c2["5.0"] --- c3["4.6"]
    end
  end
```

## Código de ejemplo

```java
public class Cine {
    public static void main(String[] args) {
        // 0 = libre, 1 = ocupada
        int[][] sala = {
            {1, 1, 0, 0, 1},
            {0, 1, 1, 1, 0},
            {0, 0, 0, 1, 1},
            {1, 0, 0, 0, 0}
        };
        int ocupadas = 0;
        for (int i = 0; i < sala.length; i++) {
            int fila = 0;
            for (int j = 0; j < sala[i].length; j++) {
                System.out.print(sala[i][j] == 1 ? "■ " : "□ ");
                fila += sala[i][j];
            }
            System.out.println("  fila " + (char) ('A' + i) + ": " + fila + " ocupadas");
            ocupadas += fila;
        }
        System.out.println("Ocupación: " + ocupadas + " de " + sala.length * sala[0].length);
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Promedio por estudiante y por evaluación

Recorre la matriz por filas (promedio de cada estudiante) y por columnas (promedio de cada evaluación).

```java
double[][] n = {{3.5, 4.0, 4.2, 3.8}, {2.8, 3.1, 3.5, 4.0}, {4.8, 4.5, 5.0, 4.6}};
String[] est = {"Ana", "Luis", "Sofía"};
for (int f = 0; f < n.length; f++) {
    double s = 0;
    for (int c = 0; c < n[f].length; c++) s += n[f][c];
    System.out.printf("%s: %.2f%n", est[f], s / n[f].length);
}
for (int c = 0; c < n[0].length; c++) {
    double s = 0;
    for (int f = 0; f < n.length; f++) s += n[f][c];
    System.out.printf("Evaluación %d: %.2f%n", c + 1, s / n.length);
}
```

Salida / resultado:

```text
Ana: 3,88
Luis: 3,35
Sofía: 4,73
Evaluación 1: 3,70
...
```

**Por qué funciona:** por filas: el for externo recorre filas; por columnas: el for externo recorre columnas.

### Ejemplo 2: Tablero de triqui

Verifica si un jugador ganó en alguna fila.

```java
static boolean ganaFila(char[][] t, char j) {
    for (char[] fila : t)
        if (fila[0] == j && fila[1] == j && fila[2] == j) return true;
    return false;
}
```

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Declara una matriz de 4 × 3 de enteros y llénala con el valor fila + columna.

<details><summary>Ver solución</summary>

`for (f…) for (c…) m[f][c] = f + c;`

</details>

2. Muestra una matriz con formato de tabla.

<details><summary>Ver solución</summary>

Imprime cada elemento con `printf("%5d", m[f][c])` y un println al final de cada fila.

</details>

3. ¿Qué valores dan `m.length` y `m[0].length` en `new int[4][7]`?

<details><summary>Ver solución</summary>

4 filas y 7 columnas.

</details>

### Intermedio

4. Suma todos los elementos de una matriz y cuenta cuántos son negativos.

<details><summary>Ver solución</summary>

Dos for anidados con un acumulador y un contador.

</details>

5. Encuentra el mayor elemento de una matriz y su posición (fila y columna).

<details><summary>Ver solución</summary>

Guarda fMax y cMax y compara con m[fMax][cMax].

</details>

6. Suma la diagonal principal de una matriz cuadrada.

<details><summary>Ver solución</summary>

`for (int i = 0; i < n; i++) s += m[i][i];`

</details>

### Avanzado

7. Verifica si una matriz cuadrada es simétrica (m[i][j] == m[j][i]).

<details><summary>Ver solución</summary>

Compara solo la mitad superior: j desde i + 1.

</details>

8. Completa el triqui: verifica columnas y las dos diagonales además de las filas.

<details><summary>Ver solución</summary>

Diagonales: t[0][0], t[1][1], t[2][2] y t[0][2], t[1][1], t[2][0].

</details>

9. Buscaminas: dada una matriz con minas (‘*’), calcula para cada casilla el número de minas vecinas.

<details><summary>Ver solución</summary>

Para cada casilla recorre df y dc de −1 a 1, verifica los límites y cuenta los ‘*’.

</details>

## Taller en clase

1. Lee una matriz de 3×3 y muestra la suma de cada fila y de cada columna.
2. Programa que diga si una matriz cuadrada es simétrica (m[i][j] == m[j][i]).
3. Matriz de notas: 5 estudiantes × 3 cortes. Calcula la definitiva de cada estudiante (30-30-40) y el promedio de cada corte.
4. Reserva de sillas: el usuario elige fila y columna; si está libre se ocupa, si no se avisa.

## Reto de la semana

Suma de dos matrices y multiplicación de matrices (valida que las dimensiones sean compatibles).

## Evidencia de aprendizaje

Parcial del segundo corte. Segunda entrega del proyecto (sustentación en la sesión 2).

## Lectura

Liang (2012), secciones 7.1 a 7.4.

## Videos y recursos

- [Buscar en YouTube: matrices bidimensionales java ejercicios](https://www.youtube.com/results?search_query=matrices+bidimensionales+java+ejercicios)
- [Buscar en YouTube: matrices en java ejercicios](https://www.youtube.com/results?search_query=matrices+en+java+ejercicios)
- [Buscar en YouTube: arreglos bidimensionales java](https://www.youtube.com/results?search_query=arreglos+bidimensionales+java)

## Código en este repositorio

- [ArreglosMatricesCASOS](../../ArreglosMatricesCASOS)
