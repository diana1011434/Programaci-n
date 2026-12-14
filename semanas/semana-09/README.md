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

## ¿Dónde se usa esto?

- **Buscar un contacto:** Buscar a “Camila” en tu celular es una búsqueda en un arreglo de contactos.
- **Estadísticas deportivas:** Goles por partido, el máximo goleador, cuántos partidos ganados: todo sale de recorrer arreglos.
- **Inventario:** Una tienda cuenta cuántos productos están por debajo del stock mínimo recorriendo su arreglo de existencias.

## Material de clase

- [Taller de arreglos e instrucciones repetitivas](../../material/semana-09/taller-arreglos.pdf) (PDF, 1.0 MB)

## Programa completo en Java: Búsqueda, conteo e inversión de un arreglo

Escribe un valor y mira cómo la búsqueda secuencial recorre el arreglo casilla por casilla, contando comparaciones. También puedes contar cuántas veces aparece un valor e invertir el arreglo intercambiando los extremos.

![Búsqueda, conteo e inversión de un arreglo](../../java/semana-09/BuscadorArreglo.png)

Código: [BuscadorArreglo.java](../../java/semana-09/BuscadorArreglo.java)

Para ejecutarlo: `java BuscadorArreglo.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega un botón para ordenar el arreglo y luego implementa la búsqueda binaria animada.
2. Agrega las operaciones suma, máximo y "eliminar duplicados".
3. Cuenta cuántas comparaciones hace la búsqueda en el peor caso y en el promedio.
4. Agrega la rotación del arreglo una posición a la derecha.

## Explicación

### Búsqueda lineal

Recorre posición por posición hasta encontrar el valor o terminar. Retorna la posición o -1 si no está. En el peor caso revisa todos los elementos.

### Máximo y mínimo

Se inicializa con el primer elemento (no con 0, porque todos podrían ser negativos) y se compara con los demás.

### Paso por referencia

Al pasar un arreglo a un método se pasa la **referencia**: si el método modifica `a[i]`, el cambio se ve afuera. Para trabajar sin dañar el original, copia con `Arrays.copyOf`.

### Clase Arrays

`Arrays.toString(a)` lo muestra, `Arrays.sort(a)` lo ordena, `Arrays.fill(a, v)` lo llena. Importa `java.util.Arrays`.

## Diagrama: Búsqueda lineal

```mermaid
flowchart TD
  A["i = 0, pos = -1"] --> B{"i < n y pos = -1"}
  B -- Sí --> C{"a[i] = buscado"}
  C -- Sí --> D["pos = i"] --> B
  C -- No --> E["i++"] --> B
  B -- No --> F{"pos = -1"}
  F -- Sí --> G[/"No está"/]
  F -- No --> H[/"Está en la posición pos"/]
```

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

## Ejemplos resueltos

### Ejemplo 1: Mayor, menor y su posición

Encuentra la temperatura máxima y mínima del día y la hora en que ocurrieron.

```java
double[] t = {14, 13, 12, 12, 13, 15, 18, 21, 23, 24, 22, 19};
int iMax = 0, iMin = 0;
for (int i = 1; i < t.length; i++) {
    if (t[i] > t[iMax]) iMax = i;
    if (t[i] < t[iMin]) iMin = i;
}
System.out.println("Máx " + t[iMax] + " a las " + iMax * 2 + " h");
System.out.println("Mín " + t[iMin] + " a las " + iMin * 2 + " h");
```

Salida / resultado:

```text
Máx 24.0 a las 18 h
Mín 12.0 a las 4 h
```

**Por qué funciona:** se guarda el índice del mayor, no solo el valor, para saber dónde está.

### Ejemplo 2: Frecuencia de valores

Cuenta cuántas veces sale cada cara al lanzar un dado 600 veces.

```java
int[] caras = new int[7];        // usamos índices 1..6
for (int i = 0; i < 600; i++) caras[(int) (Math.random() * 6) + 1]++;
for (int c = 1; c <= 6; c++) System.out.println(c + ": " + caras[c]);
```

Salida / resultado:

```text
1: 97
2: 104
...
```

**Por qué funciona:** el valor obtenido se usa como índice del contador: una técnica muy usada.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Cuenta cuántos números pares hay en un arreglo.

<details><summary>Ver solución</summary>

`int c = 0; for (int x : a) if (x % 2 == 0) c++;`

</details>

2. Suma los elementos de las posiciones impares de un arreglo.

<details><summary>Ver solución</summary>

`for (int i = 1; i < a.length; i += 2) s += a[i];`

</details>

3. Busca un nombre en un arreglo de String y di si está.

<details><summary>Ver solución</summary>

Recorre y compara con `equals` (nunca con == en String).

</details>

### Intermedio

4. Copia en un nuevo arreglo solo los números positivos.

<details><summary>Ver solución</summary>

```java
int c = 0;
for (int x : a) if (x > 0) c++;
int[] pos = new int[c];
int k = 0;
for (int x : a) if (x > 0) pos[k++] = x;
```

</details>

5. Verifica si un arreglo está ordenado de menor a mayor.

<details><summary>Ver solución</summary>

```java
boolean ord = true;
for (int i = 1; i < a.length && ord; i++) if (a[i] < a[i - 1]) ord = false;
```

</details>

6. Rota un arreglo una posición a la derecha: {1,2,3,4} → {4,1,2,3}.

<details><summary>Ver solución</summary>

```java
int ult = a[a.length - 1];
for (int i = a.length - 1; i > 0; i--) a[i] = a[i - 1];
a[0] = ult;
```

</details>

7. Elimina el elemento de la posición p desplazando los demás a la izquierda.

<details><summary>Ver solución</summary>

`for (int i = p; i < n - 1; i++) a[i] = a[i + 1]; n--;`

</details>

### Avanzado

8. Encuentra el valor que más se repite (la moda) en un arreglo de notas enteras de 0 a 5.

<details><summary>Ver solución</summary>

Usa un arreglo contador de 6 posiciones y luego busca el índice del mayor contador.

</details>

9. Une dos arreglos ordenados en uno solo ordenado sin usar sort (mezcla).

<details><summary>Ver solución</summary>

```java
int[] r = new int[a.length + b.length];
int i = 0, j = 0, k = 0;
while (i < a.length && j < b.length) r[k++] = a[i] <= b[j] ? a[i++] : b[j++];
while (i < a.length) r[k++] = a[i++];
while (j < b.length) r[k++] = b[j++];
```

</details>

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
- [Buscar en YouTube: busqueda lineal en arreglos java](https://www.youtube.com/results?search_query=busqueda+lineal+en+arreglos+java)
- [Buscar en YouTube: ejercicios de arreglos java resueltos](https://www.youtube.com/results?search_query=ejercicios+de+arreglos+java+resueltos)

## Código en este repositorio

- [Arreglos](../../Arreglos)
