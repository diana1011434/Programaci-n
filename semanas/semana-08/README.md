# Semana 8: Ciclo for e introducción a los arreglos

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Repeticiones con número conocido de vueltas, ciclos anidados y la primera estructura de datos.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-8

## Objetivos

- Usar el ciclo `for` y elegir entre for, while y do-while.
- Escribir ciclos anidados (tablas, patrones).
- Declarar, crear y recorrer un arreglo unidimensional.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | ¿Cuándo for y cuándo while? |
| 35 min | for, ciclos anidados, break y continue |
| 55 min | Taller de patrones con asteriscos y tablas de multiplicar |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 40 min | Arreglos: declaración, creación, índices, length |
| 55 min | Laboratorio de arreglos |
| 15 min | Quiz |

## Explicación

### for

`for (inicialización; condición; actualización)`. Úsalo cuando sabes cuántas vueltas darás. `break` sale del ciclo; `continue` salta a la siguiente vuelta.

### Ciclos anidados

Por cada vuelta del ciclo externo, el interno da todas sus vueltas. Un for de 10 dentro de otro de 10 ejecuta el cuerpo 100 veces.

### Arreglo

Colección de tamaño fijo de elementos del **mismo tipo**. `int[] notas = new int[5];` crea 5 posiciones (0 a 4) en cero. `notas.length` da el tamaño. Acceder a `notas[5]` lanza `ArrayIndexOutOfBoundsException`.

### Recorrido

`for (int i = 0; i < a.length; i++)` recorre con índice. El for-each `for (int x : a)` es más corto, pero no permite modificar ni conocer la posición.

## Código de ejemplo

```java
public class TablaYArreglo {
    public static void main(String[] args) {
        // Ciclos anidados: tablas del 1 al 3
        for (int t = 1; t <= 3; t++) {
            for (int i = 1; i <= 10; i++) {
                System.out.print(t * i + "\t");
            }
            System.out.println();
        }

        // Arreglo: temperaturas de la semana
        double[] temp = {14.5, 16.0, 13.2, 18.7, 17.1, 15.4, 12.9};
        double suma = 0;
        for (int i = 0; i < temp.length; i++) {
            suma += temp[i];
        }
        System.out.printf("Promedio semanal: %.1f °C%n", suma / temp.length);
    }
}
```

## Taller en clase

1. Imprime con for anidados: un triángulo rectángulo de asteriscos de altura n, y luego una pirámide centrada.
2. Muestra los números primos entre 1 y 100.
3. Lee 10 edades en un arreglo y muestra la mayor, la menor y el promedio.
4. Lee 8 números en un arreglo y muéstralos en orden inverso.

## Reto de la semana

Simula 1.000 lanzamientos de un dado y guarda en un arreglo de 6 posiciones cuántas veces salió cada cara. Muestra un histograma con asteriscos.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2012), secciones 6.1, 6.2, 6.6 y 6.7.

## Videos y recursos

- [Video del parcelador: arreglos](https://www.youtube.com/watch?v=v5rPVciWAvw)
- [Buscar en YouTube: ciclo for anidado java patrones](https://www.youtube.com/results?search_query=ciclo+for+anidado+java+patrones)

## Código en este repositorio

- [Arreglos](../../Arreglos)
