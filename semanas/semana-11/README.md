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

## Explicación

### Matriz

Arreglo de arreglos. `int[][] m = new int[3][4];` tiene 3 filas y 4 columnas. `m.length` = filas; `m[0].length` = columnas.

### Recorrido por filas

El ciclo externo recorre filas (`i`) y el interno columnas (`j`): `m[i][j]`. Para recorrer por columnas, intercambia los ciclos.

### Diagonales

En una matriz cuadrada, la principal cumple `i == j` y la secundaria `i + j == n - 1`.

### Inicialización directa

`int[][] m = {{1, 2, 3}, {4, 5, 6}};` crea 2 filas y 3 columnas.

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

## Código en este repositorio

- [ArreglosMatricesCASOS](../../ArreglosMatricesCASOS)
