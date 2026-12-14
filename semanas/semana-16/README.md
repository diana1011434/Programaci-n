# Semana 16: Recursión avanzada y cierre del proyecto

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Torres de Hanói, búsqueda binaria recursiva y entrega final del proyecto.

**Entrega 3 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-16

## Objetivos

- Resolver problemas clásicos con recursión: Hanói y búsqueda binaria.
- Integrar todos los temas del curso en el proyecto final.
- Sustentar el proyecto explicando el código.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Las Torres de Hanói con discos reales o virtuales |
| 35 min | Hanói y búsqueda binaria recursiva |
| 55 min | Laboratorio y ajustes finales del proyecto |
| 15 min | Indicaciones de la sustentación |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 100 min | Sustentación de la entrega 3 del proyecto por equipos |
| 20 min | Retroalimentación y supletorios |

## ¿Dónde se usa esto?

- **Backtracking en la vida real:** Resolver un sudoku, encontrar la salida de un laberinto o armar horarios sin cruces se hace probando opciones y retrocediendo: recursión.
- **Tu proyecto:** Esta semana se sustenta la entrega final: todo lo aprendido en un programa completo.

## Material de clase

- [Ejemplo de proyecto: EcoGest](../../material/semana-16/ejemplo-proyecto-ecogest.pdf) (PDF, 2.1 MB)
- [Idea de proyecto: laberinto recursivo con interfaz gráfica](../../material/semana-16/laberinto-recursivo.pdf) (PDF, 3.9 MB)

## Programa completo en Java: Laberinto con backtracking

Genera un laberinto nuevo con recursión (excavando pasillos al azar) y lo resuelve con backtracking: prueba un camino y, si llega a un callejón sin salida, retrocede. El camino final queda en verde y los intentos fallidos en rosado.

![Laberinto con backtracking](../../java/semana-16/LaberintoRecursivo.png)

Código: [LaberintoRecursivo.java](../../java/semana-16/LaberintoRecursivo.java)

Para ejecutarlo: `java LaberintoRecursivo.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Cambia el orden en que se prueban las direcciones y compara cuántas casillas se exploran.
2. Permite hacer clic para poner la salida en otra casilla.
3. Cuenta la longitud del camino final.
4. Agrega un modo en que el usuario recorra el laberinto con las flechas del teclado.

## Explicación

### Torres de Hanói

Para mover n discos de A a C: mover n − 1 de A a B, mover el grande de A a C, mover n − 1 de B a C. Se necesitan 2ⁿ − 1 movimientos.

### Búsqueda binaria recursiva

En un arreglo ordenado, compara con el del medio: si es menor busca en la mitad izquierda, si es mayor en la derecha. Cada llamada descarta la mitad: muy pocas comparaciones.

### Preparar la sustentación

Cada integrante debe poder explicar cualquier parte del código y hacer un cambio pequeño en vivo. Lleva casos de prueba preparados.

## Diagrama: Torres de Hanói con 3 discos

Para mover n discos: mueve n − 1 a la torre auxiliar, mueve el grande, y vuelve a mover los n − 1 encima. Son 2ⁿ − 1 movimientos.

```mermaid
flowchart TD
  H3["hanoi(3, A, C, B)"] --> H2a["hanoi(2, A, B, C)"]
  H3 --> M3["mover disco 3: A → C"]
  H3 --> H2b["hanoi(2, B, C, A)"]
  H2a --> m1["A → C, A → B, C → B"]
  H2b --> m2["B → A, B → C, A → C"]
```

## Código de ejemplo

```java
public class Clasicos {
    static void hanoi(int n, char origen, char destino, char aux) {
        if (n == 0) return;
        hanoi(n - 1, origen, aux, destino);
        System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
        hanoi(n - 1, aux, destino, origen);
    }
    static int binaria(int[] a, int x, int ini, int fin) {
        if (ini > fin) return -1;                 // no está
        int mid = (ini + fin) / 2;
        if (a[mid] == x) return mid;
        if (x < a[mid]) return binaria(a, x, ini, mid - 1);
        return binaria(a, x, mid + 1, fin);
    }
    public static void main(String[] args) {
        hanoi(3, 'A', 'C', 'B');
        int[] a = {3, 8, 15, 21, 34, 50, 77, 90};
        System.out.println(binaria(a, 34, 0, a.length - 1));   // 4
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Torres de Hanói

Muestra los movimientos para pasar n discos de la torre A a la C.

```java
static int movs = 0;
static void hanoi(int n, char origen, char destino, char aux) {
    if (n == 0) return;
    hanoi(n - 1, origen, aux, destino);
    System.out.println("Disco " + n + ": " + origen + " -> " + destino);
    movs++;
    hanoi(n - 1, aux, destino, origen);
}
```

Salida / resultado:

```text
Disco 1: A -> C
Disco 2: A -> B
Disco 1: C -> B
Disco 3: A -> C
Disco 1: B -> A
Disco 2: B -> C
Disco 1: A -> C
(7 movimientos)
```

### Ejemplo 2: Permutaciones de una palabra

Genera todas las formas de ordenar las letras de una palabra.

```java
static void permutar(String prefijo, String resto) {
    if (resto.isEmpty()) { System.out.println(prefijo); return; }
    for (int i = 0; i < resto.length(); i++)
        permutar(prefijo + resto.charAt(i),
                 resto.substring(0, i) + resto.substring(i + 1));
}
```

Salida / resultado:

```text
permutar("", "abc")
abc acb bac bca cab cba
```

**Por qué funciona:** cada nivel escoge una letra para la siguiente posición y delega el resto: n! resultados.

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Cuántos movimientos necesita Hanói con 10 discos?

<details><summary>Ver solución</summary>

2¹⁰ − 1 = 1.023.

</details>

2. ¿Cuántas permutaciones tiene una palabra de 5 letras distintas?

<details><summary>Ver solución</summary>

5! = 120.

</details>

### Intermedio

3. Genera todos los subconjuntos de {1, 2, 3}.

<details><summary>Ver solución</summary>

Para cada elemento decide incluirlo o no: 2³ = 8 subconjuntos.

</details>

4. Dibuja con asteriscos un triángulo de n filas de forma recursiva (primero el triángulo de n − 1 y luego la fila n).

<details><summary>Ver solución</summary>

`tri(n): if (n == 0) return; tri(n - 1); System.out.println("*".repeat(n));`

</details>

5. Suma de un arreglo con divide y vencerás: suma de la mitad izquierda + suma de la mitad derecha.

<details><summary>Ver solución</summary>

Caso base: un solo elemento.

</details>

### Avanzado

6. Laberinto: en una matriz con 0 (libre) y 1 (pared), encuentra si hay camino de (0,0) a la esquina opuesta.

<details><summary>Ver solución</summary>

Desde cada casilla libre no visitada, marca visitada y prueba las 4 direcciones recursivamente; si ninguna sirve, retrocede (backtracking).

</details>

7. Problema de las N reinas para N = 4: coloca 4 reinas sin que se ataquen.

<details><summary>Ver solución</summary>

Coloca una reina por fila; en cada fila prueba cada columna segura y avanza; si no hay, retrocede. Hay 2 soluciones para N = 4.

</details>

8. Flood fill (balde de pintura): cambia el color de una región conectada de una matriz.

<details><summary>Ver solución</summary>

fill(f, c): si fuera de límites o color distinto, termina; si no, pinta y llama a las 4 vecinas.

</details>

## Taller en clase

1. Ejecuta hanoi con 3 y 4 discos y verifica que el número de movimientos es 2ⁿ − 1.
2. Cuenta cuántas llamadas hace la búsqueda binaria en un arreglo de 1.000 elementos en el peor caso.
3. Revisa tu proyecto con la rúbrica y corrige lo que falte.

## Reto de la semana

Dibuja en consola un fractal sencillo (por ejemplo, una regla con marcas recursivas).

## Evidencia de aprendizaje

Tercera entrega del proyecto de auto-estudio con sustentación. Supletorios para quienes tengan permiso.

## Lectura

Downey (2020), secciones 4.8 y 4.9.

## Videos y recursos

- [Video del parcelador: recursión (lista de reproducción)](https://www.youtube.com/watch?v=cum3OrpURzc&list=PLkeaG1zpPTHhXOfy-mFbdqd1Zz4GnjcpC&index=23)
- [Buscar en YouTube: torres de hanoi recursion java](https://www.youtube.com/results?search_query=torres+de+hanoi+recursion+java)
- [Buscar en YouTube: backtracking explicacion](https://www.youtube.com/results?search_query=backtracking+explicacion)

## Código en este repositorio

- [13. Torre de Hanói](../../13.%20Torre%20de%20Hanói)
- [14. Búsqueda Binaria](../../14.%20Búsqueda%20Binaria)
- [TorresHanoiGrafico](../../TorresHanoiGrafico)
- [MenuRecursividad](../../MenuRecursividad)
