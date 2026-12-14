# Semana 9: Arreglos: búsqueda, conteo y operaciones

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Algoritmos clásicos sobre arreglos: buscar, contar, máximos, copiar e invertir.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-9

## Objetivos

- Implementar búsqueda lineal, conteo de ocurrencias y búsqueda de máximo y mínimo.
- Pasar arreglos a métodos y retornarlos.
- Entender que los arreglos se pasan por referencia.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Lectura comentada: ¿por qué los índices empiezan en cero? (Dijkstra) |
| 40 min | Algoritmos sobre arreglos |
| 50 min | Laboratorio: recorrer, buscar, invertir |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Arreglos como parámetros; Arrays.toString, Arrays.sort, copias |
| 60 min | Taller: estadísticas de un curso |
| 15 min | Quiz |

## Explicación

### Búsqueda lineal

Recorre posición por posición hasta encontrar el valor o terminar. Retorna la posición o -1 si no está. En el peor caso revisa todos los elementos.

### Máximo y mínimo

Se inicializa con el primer elemento (no con 0, porque todos podrían ser negativos) y se compara con los demás.

### Paso por referencia

Al pasar un arreglo a un método se pasa la **referencia**: si el método modifica `a[i]`, el cambio se ve afuera. Para trabajar sin dañar el original, copia con `Arrays.copyOf`.

### Clase Arrays

`Arrays.toString(a)` lo muestra, `Arrays.sort(a)` lo ordena, `Arrays.fill(a, v)` lo llena. Importa `java.util.Arrays`.

## Código de ejemplo

```java
import java.util.Arrays;

public class Estadisticas {
    static int buscar(int[] a, int x) {
        for (int i = 0; i < a.length; i++)
            if (a[i] == x) return i;
        return -1;
    }
    static int contar(int[] a, int x) {
        int c = 0;
        for (int v : a) if (v == x) c++;
        return c;
    }
    static int maximo(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) if (a[i] > max) max = a[i];
        return max;
    }
    public static void main(String[] args) {
        int[] votos = {3, 1, 3, 2, 3, 1, 2, 3};
        System.out.println(Arrays.toString(votos));
        System.out.println("¿Dónde está el 2? " + buscar(votos, 2));
        System.out.println("Votos por el 3: " + contar(votos, 3));
        System.out.println("Máximo: " + maximo(votos));
    }
}
```

## Taller en clase

1. Método que reciba un arreglo de notas y retorne cuántas son aprobatorias (≥ 3.0).
2. Método que retorne un arreglo nuevo con los elementos pares de otro.
3. Método que diga si un arreglo está ordenado de menor a mayor.
4. Programa que lea las ventas de 12 meses y muestre el mes de mayor venta, el de menor y cuántos meses superaron el promedio.

## Reto de la semana

Elimina los elementos repetidos de un arreglo y retorna un arreglo nuevo sin duplicados, conservando el orden.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2012), secciones 6.1, 6.2, 6.6 y 6.7. Complementaria: “Why numbering should start at zero” (Dijkstra), en el aula virtual.

## Videos y recursos

- [E. W. Dijkstra: Why numbering should start at zero](https://www.cs.utexas.edu/~EWD/transcriptions/EWD08xx/EWD831.html)
- [Buscar en YouTube: busqueda lineal arreglos java](https://www.youtube.com/results?search_query=busqueda+lineal+arreglos+java)

## Código en este repositorio

- [Arreglos](../../Arreglos)
