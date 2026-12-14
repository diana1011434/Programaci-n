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

## Explicación

### Tres pasos

1) ¿Cuál es el caso más pequeño que sé resolver directo? 2) ¿Cómo hago el problema un poco más pequeño? 3) Si la llamada pequeña ya funcionara, ¿cómo combino su resultado?

### Fibonacci

fib(n) = fib(n − 1) + fib(n − 2), con fib(0) = 0 y fib(1) = 1. La versión recursiva directa repite muchísimos cálculos: fib(40) hace cientos de millones de llamadas.

### Recursión en arreglos

Se trabaja con un índice: `suma(a, i) = a[i] + suma(a, i + 1)`, caso base `i == a.length`.

### ¿Cuándo usarla?

Cuando el problema es naturalmente recursivo (árboles, divide y vencerás, fractales). Si un ciclo simple lo resuelve, el ciclo suele ser más eficiente.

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

## Código en este repositorio

- [2. Secuencia de Fibonacci](../../2.%20Secuencia%20de%20Fibonacci)
- [4. Suma de Dígitos de un Número](../../4.%20Suma%20de%20Dígitos%20de%20un%20Número)
- [9. Máximo Común Divisor (MCD)](../../9.%20Máximo%20Común%20Divisor%20(MCD))
- [11. Sumatoria de un Arreglo](../../11.%20Sumatoria%20de%20un%20Arreglo)
- [12. Número de Caminos en una Grilla](../../12.%20Número%20de%20Caminos%20en%20una%20Grilla)
