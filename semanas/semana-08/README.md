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

## ¿Dónde se usa esto?

- **Listas de reproducción:** Spotify guarda las canciones de una lista en una estructura parecida a un arreglo y las recorre con un ciclo.
- **Notas de un curso:** Las 30 notas de un grupo se guardan en un arreglo para calcular promedio, máxima y cuántos aprobaron.
- **Lecturas de un sensor:** Una estación meteorológica guarda las 24 temperaturas del día en un arreglo y luego calcula estadísticas.

## Programa completo en Java: Registro de temperaturas

Guarda las temperaturas de 14 días en un arreglo double[] y, con ciclos for, calcula el promedio, la máxima, la mínima y cuántos días superaron el promedio. El resultado se ve como gráfico de barras; haz clic en una barra para cambiar su valor.

![Registro de temperaturas](../../java/semana-08/RegistroTemperaturas.png)

Código: [RegistroTemperaturas.java](../../java/semana-08/RegistroTemperaturas.java)

Para ejecutarlo: `java RegistroTemperaturas.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega la moda: la temperatura que más se repite (redondeando a entero).
2. Calcula la diferencia entre días consecutivos y marca el mayor cambio.
3. Permite elegir cuántos días tiene el registro (7, 14 o 30).
4. Muestra las temperaturas también en grados Fahrenheit con un segundo arreglo.

## Explicación

### for

`for (inicialización; condición; actualización)`. Úsalo cuando sabes cuántas vueltas darás. `break` sale del ciclo; `continue` salta a la siguiente vuelta.

### Ciclos anidados

Por cada vuelta del ciclo externo, el interno da todas sus vueltas. Un for de 10 dentro de otro de 10 ejecuta el cuerpo 100 veces.

### Arreglo

Colección de tamaño fijo de elementos del **mismo tipo**. `int[] notas = new int[5];` crea 5 posiciones (0 a 4) en cero. `notas.length` da el tamaño. Acceder a `notas[5]` lanza `ArrayIndexOutOfBoundsException`.

### Recorrido

`for (int i = 0; i < a.length; i++)` recorre con índice. El for-each `for (int x : a)` es más corto, pero no permite modificar ni conocer la posición.

## Diagrama: Un arreglo en memoria

Los índices empiezan en 0 y terminan en length − 1.

```mermaid
flowchart LR
  subgraph notas["double[] notas = new double[5]"]
    direction LR
    A["3.5<br>[0]"] --- B["4.2<br>[1]"] --- C["2.8<br>[2]"] --- D["5.0<br>[3]"] --- E["3.9<br>[4]"]
  end
```

## Diagrama: Ciclo for

Inicialización, condición y actualización en una sola línea.

```mermaid
flowchart LR
  I["i = 0"] --> C{"i < n"}
  C -- Sí --> B["cuerpo del ciclo"] --> U["i++"] --> C
  C -- No --> F["fin"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Tabla de multiplicar

Muestra la tabla de un número del 1 al 10.

```java
int n = 7;
for (int i = 1; i <= 10; i++)
    System.out.println(n + " x " + i + " = " + n * i);
```

Salida / resultado:

```text
7 x 1 = 7
7 x 2 = 14
...
7 x 10 = 70
```

**Por qué funciona:** for es ideal cuando sabes cuántas vueltas habrá.

### Ejemplo 2: Notas del grupo

Lee 5 notas en un arreglo, calcula el promedio y cuántas superan el promedio.

```java
double[] notas = {3.5, 4.2, 2.8, 5.0, 3.9};
double suma = 0;
for (int i = 0; i < notas.length; i++) suma += notas[i];
double prom = suma / notas.length;
int arriba = 0;
for (double x : notas) if (x > prom) arriba++;
System.out.printf("Promedio %.2f, %d notas por encima%n", prom, arriba);
```

Salida / resultado:

```text
Promedio 3,88, 3 notas por encima
```

**Por qué funciona:** se necesitan dos recorridos: el primero para el promedio y el segundo para comparar.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Muestra los números pares del 2 al 50 con for.

<details><summary>Ver solución</summary>

`for (int i = 2; i <= 50; i += 2) System.out.println(i);`

</details>

2. Declara un arreglo con los 12 meses del año e imprime el tercero.

<details><summary>Ver solución</summary>

`String[] meses = {"Enero", …}; System.out.println(meses[2]);`

</details>

3. ¿Qué error ocurre con `int[] a = new int[5]; a[5] = 3;`?

<details><summary>Ver solución</summary>

ArrayIndexOutOfBoundsException: los índices válidos son 0 a 4.

</details>

4. ¿Qué valor tienen los elementos de `new int[4]` y de `new String[4]`?

<details><summary>Ver solución</summary>

0 para int y null para String.

</details>

### Intermedio

5. Calcula el factorial de n con for.

<details><summary>Ver solución</summary>

```java
long f = 1;
for (int i = 2; i <= n; i++) f *= i;
```

</details>

6. Llena un arreglo con 10 números aleatorios del 1 al 100 y muéstralo.

<details><summary>Ver solución</summary>

```java
int[] a = new int[10];
for (int i = 0; i < a.length; i++) a[i] = (int) (Math.random() * 100) + 1;
System.out.println(java.util.Arrays.toString(a));
```

</details>

7. Muestra un arreglo al revés.

<details><summary>Ver solución</summary>

`for (int i = a.length - 1; i >= 0; i--) System.out.print(a[i] + " ");`

</details>

### Avanzado

8. Imprime un triángulo de asteriscos de n filas con dos for anidados.

<details><summary>Ver solución</summary>

```java
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= i; j++) System.out.print("*");
    System.out.println();
}
```

</details>

9. Calcula los primeros n términos de Fibonacci y guárdalos en un arreglo.

<details><summary>Ver solución</summary>

```java
long[] f = new long[n];
f[0] = 0; if (n > 1) f[1] = 1;
for (int i = 2; i < n; i++) f[i] = f[i - 1] + f[i - 2];
```

</details>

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
- [Buscar en YouTube: ciclo for java explicacion](https://www.youtube.com/results?search_query=ciclo+for+java+explicacion)
- [Buscar en YouTube: arreglos en java desde cero](https://www.youtube.com/results?search_query=arreglos+en+java+desde+cero)

## Código en este repositorio

- [Arreglos](../../Arreglos)
