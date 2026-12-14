# Semana 15: Recursión: planteamiento de soluciones

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Pensar recursivamente: dividir el problema, confiar en la llamada y combinar.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-15

## Objetivos

- Plantear soluciones recursivas a problemas nuevos.
- Comparar soluciones recursivas e iterativas.
- Reconocer cuándo la recursión es ineficiente (Fibonacci).

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | La técnica de los tres pasos: caso base, reducir, combinar |
| 40 min | Fibonacci, suma de dígitos, MCD y búsqueda en arreglos |
| 50 min | Laboratorio: compara llamadas de factorial y Fibonacci |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 25 min | Recursivo vs. iterativo: memoria y tiempo |
| 70 min | Taller de planteamiento |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Búsquedas rápidas:** La búsqueda binaria recursiva encuentra un dato entre un millón en 20 pasos: así funcionan los índices de las bases de datos.
- **Divide y vencerás:** Muchos algoritmos profesionales (ordenamiento, compresión, gráficos) dividen el problema en mitades y lo resuelven recursivamente.

## Material de clase

- [Recursividad en Java](../../material/semana-15/recursividad.pdf) (PDF, 0.2 MB)

## Programa completo en Java: Torres de Hanói

Elige cuántos discos y el método recursivo hanoi(n, origen, destino, auxiliar) genera los movimientos; la animación los muestra uno por uno. Comprueba que para n discos se necesitan 2^n − 1 movimientos.

![Torres de Hanói](../../java/semana-15/TorresDeHanoi.png)

Código: [TorresDeHanoi.java](../../java/semana-15/TorresDeHanoi.java)

Para ejecutarlo: `java TorresDeHanoi.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Permite jugar a mano: clic en una torre de origen y luego en la de destino, validando que no se ponga un disco grande sobre uno pequeño.
2. Muestra al lado la lista de movimientos (A → C, A → B, …).
3. Escribe la relación de recurrencia y calcula cuánto tardaría con 64 discos a un movimiento por segundo.
4. Cuenta las llamadas recursivas y compáralas con los movimientos.

## Explicación

### Tres pasos

1) ¿Cuál es el caso más pequeño que sé resolver directo? 2) ¿Cómo hago el problema un poco más pequeño? 3) Si la llamada pequeña ya funcionara, ¿cómo combino su resultado?

### Fibonacci

fib(n) = fib(n − 1) + fib(n − 2), con fib(0) = 0 y fib(1) = 1. La versión recursiva directa repite muchísimos cálculos: fib(40) hace cientos de millones de llamadas.

### Recursión en arreglos

Se trabaja con un índice: `suma(a, i) = a[i] + suma(a, i + 1)`, caso base `i == a.length`.

### ¿Cuándo usarla?

Cuando el problema es naturalmente recursivo (árboles, divide y vencerás, fractales). Si un ciclo simple lo resuelve, el ciclo suele ser más eficiente.

## Diagrama: Árbol de llamadas de fibonacci(5)

fib(3) y fib(2) se calculan varias veces: por eso la versión recursiva simple es lenta para n grandes.

```mermaid
flowchart TD
  A["fib(5)"] --> B["fib(4)"]
  A --> C["fib(3)"]
  B --> D["fib(3)"]
  B --> E["fib(2)"]
  C --> F["fib(2)"]
  C --> G["fib(1)"]
  D --> H["fib(2)"]
  D --> I["fib(1)"]
```

## Código de ejemplo

```java
public class Plantear {
    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }
    static int fibIterativo(int n) {
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) { int t = a + b; a = b; b = t; }
        return a;
    }
    static int mcd(int a, int b) {        // Euclides
        if (b == 0) return a;
        return mcd(b, a % b);
    }
    static int sumaArreglo(int[] a, int i) {
        if (i == a.length) return 0;
        return a[i] + sumaArreglo(a, i + 1);
    }
    public static void main(String[] args) {
        System.out.println(fib(10) + " = " + fibIterativo(10));
        System.out.println(mcd(84, 36));
        System.out.println(sumaArreglo(new int[]{4, 8, 15, 16, 23, 42}, 0));
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Búsqueda binaria recursiva

Busca un valor en un arreglo ordenado descartando la mitad en cada llamada.

```java
static int buscar(int[] a, int x, int ini, int fin) {
    if (ini > fin) return -1;                    // no está
    int mid = (ini + fin) / 2;
    if (a[mid] == x) return mid;
    if (x < a[mid]) return buscar(a, x, ini, mid - 1);
    return buscar(a, x, mid + 1, fin);
}
```

Salida / resultado:

```text
buscar({2,5,8,12,16,23,38}, 23, 0, 6) = 5
```

**Por qué funciona:** cada llamada trabaja con la mitad del rango: log₂ n llamadas como máximo.

### Ejemplo 2: Suma de los dígitos

sumaDigitos(n) = n % 10 + sumaDigitos(n / 10).

```java
static int sumaDigitos(int n) {
    if (n < 10) return n;
    return n % 10 + sumaDigitos(n / 10);
}
```

Salida / resultado:

```text
sumaDigitos(4821) = 15
```

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Fibonacci recursivo: fib(0) = 0, fib(1) = 1.

<details><summary>Ver solución</summary>

`return n < 2 ? n : fib(n - 1) + fib(n - 2);`

</details>

2. Cuenta regresiva recursiva de n a 0.

<details><summary>Ver solución</summary>

`if (n < 0) return; System.out.println(n); cuenta(n - 1);`

</details>

3. Mayor elemento de un arreglo de forma recursiva.

<details><summary>Ver solución</summary>

`mayor(a, i) = i == a.length - 1 ? a[i] : Math.max(a[i], mayor(a, i + 1));`

</details>

### Intermedio

4. MCD recursivo de Euclides.

<details><summary>Ver solución</summary>

`return b == 0 ? a : mcd(b, a % b);`

</details>

5. Suma los elementos de un arreglo recursivamente.

<details><summary>Ver solución</summary>

`return i == a.length ? 0 : a[i] + suma(a, i + 1);`

</details>

6. Mide el tiempo de fib(40) recursivo y compáralo con uno iterativo.

<details><summary>Ver solución</summary>

El recursivo tarda segundos (≈ 300 millones de llamadas); el iterativo, microsegundos.

</details>

### Avanzado

7. Fibonacci con memoización: guarda los resultados en un arreglo para no repetir cálculos.

<details><summary>Ver solución</summary>

`if (memo[n] != 0) return memo[n]; return memo[n] = fib(n-1) + fib(n-2);`

</details>

8. Genera todas las cadenas binarias de longitud n.

<details><summary>Ver solución</summary>

`gen(prefijo, n): si n == 0 imprime; si no gen(prefijo + "0", n - 1) y gen(prefijo + "1", n - 1).`

</details>

9. Cuenta de cuántas formas se puede subir una escalera de n peldaños dando pasos de 1 o 2.

<details><summary>Ver solución</summary>

formas(n) = formas(n − 1) + formas(n − 2), con formas(1) = 1 y formas(2) = 2: es Fibonacci.

</details>

## Taller en clase

1. Plantea con los tres pasos y programa: suma de los dígitos de un número.
2. Máximo de un arreglo de forma recursiva.
3. Mide el tiempo de fib(35) recursivo e iterativo con `System.nanoTime()` y explica la diferencia.
4. Cuenta las formas de subir una escalera de n escalones dando pasos de 1 o 2.

## Reto de la semana

Genera todas las combinaciones de una cadena de 3 letras (permutaciones) con recursión.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Downey (2020), secciones 4.8 y 4.9.

## Videos y recursos

- [Video del parcelador: recursión](https://www.youtube.com/watch?v=ngCos392W4w)
- [Buscar en YouTube: busqueda binaria recursiva java](https://www.youtube.com/results?search_query=busqueda+binaria+recursiva+java)
- [Buscar en YouTube: fibonacci recursivo memoizacion](https://www.youtube.com/results?search_query=fibonacci+recursivo+memoizacion)

## Código en este repositorio

- [2. Secuencia de Fibonacci](../../2.%20Secuencia%20de%20Fibonacci)
- [4. Suma de Dígitos de un Número](../../4.%20Suma%20de%20Dígitos%20de%20un%20Número)
- [9. Máximo Común Divisor (MCD)](../../9.%20Máximo%20Común%20Divisor%20(MCD))
- [11. Sumatoria de un Arreglo](../../11.%20Sumatoria%20de%20un%20Arreglo)
- [12. Número de Caminos en una Grilla](../../12.%20Número%20de%20Caminos%20en%20una%20Grilla)
