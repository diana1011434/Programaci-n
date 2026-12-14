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

## ¿Dónde se usa esto?

- **Carpetas dentro de carpetas:** Calcular el tamaño de una carpeta que tiene subcarpetas es naturalmente recursivo: el tamaño es la suma del tamaño de sus partes.
- **Fractales:** Los helechos, los copos de nieve y los árboles generados por computador se dibujan con recursión.
- **Relaciones de recurrencia:** El interés compuesto, el crecimiento de una población o los pasos de un algoritmo se describen con fórmulas recursivas.

## Material de clase

- [Laboratorio: cadenas y recursión](../../material/semana-14/laboratorio-cadenas-y-recursion.pdf) (PDF, 4.7 MB)

## Programa completo en Java: Palíndromo recursivo

Escribe una frase y el programa verifica si es palíndromo con un método recursivo. La pila de llamadas se dibuja: cada llamada compara el primer y el último carácter y se llama de nuevo con el centro, hasta llegar al caso base.

![Palíndromo recursivo](../../java/semana-14/PalindromoRecursivo.png)

Código: [PalindromoRecursivo.java](../../java/semana-14/PalindromoRecursivo.java)

Para ejecutarlo: `java PalindromoRecursivo.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Escribe una versión recursiva que invierta la cadena y compárala con la original.
2. Cuenta las vocales de una frase con un método recursivo.
3. Implementa la versión iterativa con un ciclo y compara cuál es más clara.
4. Muestra la relación de recurrencia T(n) = T(n - 2) + 1 y calcula cuántas llamadas hace para n letras.

## Explicación

### Relación de recurrencia

Define un valor en términos de valores anteriores: n! = n × (n − 1)! con 0! = 1. Tiene un **caso base** (se responde directo) y un **caso recursivo** (se reduce el problema).

### Método recursivo

Un método que se llama a sí mismo con un problema más pequeño. Si falta el caso base o el problema no se reduce, se agota la pila: `StackOverflowError`.

### Pila de llamadas

Cada llamada queda “en espera” hasta que la siguiente retorna. Al llegar al caso base, los resultados regresan en orden inverso.

### Recursión con cadenas

Invertir “hola” = invertir(“ola”) + “h”. El caso base es la cadena vacía o de un carácter.

## Diagrama: Pila de llamadas de factorial(4)

Cada llamada espera el resultado de la siguiente; el caso base detiene la recursión.

```mermaid
flowchart TD
  F4["factorial(4)<br>4 × factorial(3)"] --> F3["factorial(3)<br>3 × factorial(2)"]
  F3 --> F2["factorial(2)<br>2 × factorial(1)"]
  F2 --> F1["factorial(1)<br>caso base: 1"]
  F1 -. "devuelve 1" .-> F2
  F2 -. "devuelve 2" .-> F3
  F3 -. "devuelve 6" .-> F4
  F4 -. "devuelve 24" .-> R(["resultado 24"])
```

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

## Ejemplos resueltos

### Ejemplo 1: Factorial recursivo

n! = n × (n − 1)! y 0! = 1.

```java
static long factorial(int n) {
    if (n <= 1) return 1;            // caso base
    return n * factorial(n - 1);     // caso recursivo
}
```

Salida / resultado:

```text
factorial(5) = 120
```

### Ejemplo 2: Invertir una cadena recursivamente

El inverso de una cadena es el inverso del resto seguido del primer carácter.

```java
static String invertir(String s) {
    if (s.length() <= 1) return s;
    return invertir(s.substring(1)) + s.charAt(0);
}
```

Salida / resultado:

```text
invertir("hola") = "aloh"
```

**Por qué funciona:** el problema se reduce en un carácter en cada llamada hasta llegar a una cadena de un carácter.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Cuáles son las dos partes de toda función recursiva?

<details><summary>Ver solución</summary>

Caso base (detiene la recursión) y caso recursivo (se llama con un problema más pequeño).

</details>

2. Escribe la suma de 1 a n recursiva.

<details><summary>Ver solución</summary>

`return n == 0 ? 0 : n + suma(n - 1);`

</details>

3. ¿Qué pasa si olvidas el caso base?

<details><summary>Ver solución</summary>

Las llamadas nunca terminan y Java lanza StackOverflowError.

</details>

### Intermedio

4. Potencia recursiva: b^e = b × b^(e − 1).

<details><summary>Ver solución</summary>

`return e == 0 ? 1 : b * potencia(b, e - 1);`

</details>

5. Cuenta las apariciones de un carácter en una cadena de forma recursiva.

<details><summary>Ver solución</summary>

`if (s.isEmpty()) return 0; return (s.charAt(0) == c ? 1 : 0) + contar(s.substring(1), c);`

</details>

6. Escribe la relación de recurrencia del número de pasos de factorial: T(n) = T(n − 1) + 1, T(1) = 1. ¿Cuánto vale T(n)?

<details><summary>Ver solución</summary>

T(n) = n.

</details>

### Avanzado

7. Palíndromo recursivo.

<details><summary>Ver solución</summary>

`if (s.length() < 2) return true; return s.charAt(0) == s.charAt(s.length()-1) && pal(s.substring(1, s.length()-1));`

</details>

8. Convierte un número decimal a binario de forma recursiva.

<details><summary>Ver solución</summary>

`return n < 2 ? "" + n : binario(n / 2) + (n % 2);`

</details>

9. Resuelve la recurrencia del interés compuesto: C(0) = capital, C(n) = C(n − 1) × (1 + i). Implementa y compara con la fórmula C × (1 + i)^n.

<details><summary>Ver solución</summary>

Las dos dan el mismo valor; la recursiva hace n llamadas.

</details>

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
- [Buscar en YouTube: recursividad java explicacion facil](https://www.youtube.com/results?search_query=recursividad+java+explicacion+facil)
- [Buscar en YouTube: pila de llamadas recursion](https://www.youtube.com/results?search_query=pila+de+llamadas+recursion)

## Código en este repositorio

- [1. Factorial Recursivo](../../1.%20Factorial%20Recursivo)
- [3. Potencia de un Número](../../3.%20Potencia%20de%20un%20Número)
- [10. Inversión de una Cadena](../../10.%20Inversión%20de%20una%20Cadena)
- [RecursividadExplicada](../../RecursividadExplicada)
