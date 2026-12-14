# Semana 14: Cadenas y recursión: relaciones de recurrencia

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Cerramos cadenas y empezamos a pensar soluciones que se llaman a sí mismas.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-14

## Objetivos

- Identificar caso base y caso recursivo.
- Escribir relaciones de recurrencia sencillas (factorial, potencia).
- Evaluar a mano una llamada recursiva con la pila de llamadas.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Muñecas rusas, espejos enfrentados y fractales |
| 40 min | Recurrencias: definición y evaluación |
| 50 min | Laboratorio: árbol de llamadas |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | Recursión con cadenas: invertir, contar, palíndromo |
| 60 min | Taller de recursión |
| 15 min | Quiz |

## Explicación

### Relación de recurrencia

Define un valor en términos de valores anteriores: n! = n × (n − 1)! con 0! = 1. Tiene un **caso base** (se responde directo) y un **caso recursivo** (se reduce el problema).

### Método recursivo

Un método que se llama a sí mismo con un problema más pequeño. Si falta el caso base o el problema no se reduce, se agota la pila: `StackOverflowError`.

### Pila de llamadas

Cada llamada queda “en espera” hasta que la siguiente retorna. Al llegar al caso base, los resultados regresan en orden inverso.

### Recursión con cadenas

Invertir “hola” = invertir(“ola”) + “h”. El caso base es la cadena vacía o de un carácter.

## Código de ejemplo

```java
public class Recursion {
    // n! = n * (n-1)!,  0! = 1
    static long factorial(int n) {
        if (n == 0) return 1;              // caso base
        return n * factorial(n - 1);       // caso recursivo
    }
    // b^n = b * b^(n-1),  b^0 = 1
    static double potencia(double b, int n) {
        if (n == 0) return 1;
        return b * potencia(b, n - 1);
    }
    static String invertir(String s) {
        if (s.length() <= 1) return s;
        return invertir(s.substring(1)) + s.charAt(0);
    }
    public static void main(String[] args) {
        System.out.println(factorial(5));       // 120
        System.out.println(potencia(2, 10));    // 1024.0
        System.out.println(invertir("Java"));   // avaJ
    }
}
```

## Taller en clase

1. Escribe la relación de recurrencia y el método recursivo para: suma de 1 a n, cantidad de dígitos de n, producto de dos números por sumas sucesivas.
2. Haz a mano la pila de llamadas de `factorial(4)`.
3. Método recursivo que cuente cuántas veces aparece un carácter en una cadena.
4. Método recursivo que diga si una cadena es palíndromo.

## Reto de la semana

Escribe `String binario(int n)` recursivo que convierta un decimal a binario.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Downey (2020), secciones 4.8 y 4.9. Complementaria: “What is recursion?”, en el aula virtual.

## Videos y recursos

- [Buscar en YouTube: recursividad java explicacion pila de llamadas](https://www.youtube.com/results?search_query=recursividad+java+explicacion+pila+de+llamadas)

## Código en este repositorio

- [1. Factorial Recursivo](../../1.%20Factorial%20Recursivo)
- [3. Potencia de un Número](../../3.%20Potencia%20de%20un%20Número)
- [10. Inversión de una Cadena](../../10.%20Inversión%20de%20una%20Cadena)
- [RecursividadExplicada](../../RecursividadExplicada)
