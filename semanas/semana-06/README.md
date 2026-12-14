# Semana 6: Condicionales anidados y switch

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Decisiones dentro de decisiones, menús con switch y validación de datos.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-6

## Objetivos

- Escribir condicionales anidados legibles.
- Usar `switch` clásico y la forma con flecha de Java moderno.
- Validar los datos que ingresa el usuario.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Socialización de resultados del parcial 1 |
| 40 min | Condicionales anidados vs. condiciones compuestas |
| 45 min | Laboratorio: validar entradas |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 35 min | switch, case, break, default; switch con flecha |
| 60 min | Taller: menú de opciones de una calculadora |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Menús de los cajeros y del IVR:** “Marque 1 para saldo, 2 para transferencias…”: eso es un switch.
- **Clasificación de triage:** Urgencias clasifica pacientes con condiciones anidadas: primero si respira, luego el pulso, luego el dolor.
- **Facturación por estrato:** El valor de la luz en Colombia depende del estrato (switch) y del consumo (if anidado).

## Programa completo en Java: Máquina expendedora

Inserta monedas, escribe el código del producto (A1, B3…) y compra. El código se procesa con un switch y la compra se valida con condicionales anidados: ¿existe el producto?, ¿hay unidades?, ¿alcanza el dinero? Si sobra, la máquina da el cambio.

![Máquina expendedora](../../java/semana-06/MaquinaExpendedora.png)

Código: [MaquinaExpendedora.java](../../java/semana-06/MaquinaExpendedora.java)

Para ejecutarlo: `java MaquinaExpendedora.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Muestra el cambio en monedas de $1000, $500, $200, $100 y $50 usando división y residuo.
2. Agrega un modo administrador (código 99) para reponer las unidades de un producto.
3. Lleva la cuenta del dinero recaudado y del producto más vendido.
4. Reescribe el switch con la forma tradicional (case: … break;) y compara.

## Explicación

### Anidar con cuidado

Un `if` dentro de otro sirve cuando la segunda pregunta solo tiene sentido si la primera fue verdadera. Más de tres niveles suele indicar que conviene un método o una condición compuesta.

### switch

Compara una variable (`int`, `char`, `String`, enum) con valores fijos. Sin `break` la ejecución “cae” al siguiente caso. `default` atiende lo no previsto.

### switch con flecha (Java 14+)

`case 1 -> ...` no necesita `break` y puede devolver un valor: `String dia = switch (n) { case 1 -> "Lunes"; default -> "?"; };`

### Validación

Nunca confíes en los datos: verifica rangos (una nota entre 0 y 5), formatos y casos especiales antes de procesar. Un buen programa avisa con un mensaje claro.

## Diagrama: Menú con switch

Cada case es una rama; default atrapa lo que no coincide.

```mermaid
flowchart TD
  A[/"Leer opción"/] --> S{"opción"}
  S -- "1" --> O1["Consultar saldo"]
  S -- "2" --> O2["Depositar"]
  S -- "3" --> O3["Retirar"]
  S -- "4" --> O4["Salir"]
  S -- "otra" --> O5[/"Opción no válida"/]
```

## Código de ejemplo

```java
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Sumar  2. Restar  3. Multiplicar  4. Dividir");
        int op = sc.nextInt();
        System.out.print("a = "); double a = sc.nextDouble();
        System.out.print("b = "); double b = sc.nextDouble();

        switch (op) {
            case 1 -> System.out.println(a + b);
            case 2 -> System.out.println(a - b);
            case 3 -> System.out.println(a * b);
            case 4 -> {
                if (b == 0) System.out.println("No se puede dividir por cero");
                else System.out.println(a / b);
            }
            default -> System.out.println("Opción inválida");
        }
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Calculadora con switch

Lee dos números y un operador (+, -, *, /) y muestra el resultado.

```java
static double calcular(double a, char op, double b) {
    return switch (op) {
        case '+' -> a + b;
        case '-' -> a - b;
        case '*' -> a * b;
        case '/' -> {
            if (b == 0) throw new ArithmeticException("División por cero");
            yield a / b;
        }
        default -> throw new IllegalArgumentException("Operador no válido: " + op);
    };
}
```

Salida / resultado:

```text
calcular(8, '/', 2) = 4.0
```

**Por qué funciona:** el switch con flechas (Java 14+) no necesita break y puede devolver un valor.

### Ejemplo 2: Tipo de triángulo (condicional anidado)

Primero verifica que sea triángulo y, dentro, clasifícalo.

```java
if (a + b > c && a + c > b && b + c > a) {
    if (a == b && b == c) System.out.println("Equilátero");
    else if (a == b || b == c || a == c) System.out.println("Isósceles");
    else System.out.println("Escaleno");
} else {
    System.out.println("No es triángulo");
}
```

Salida / resultado:

```text
(5, 5, 8) -> Isósceles
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Lee un número del 1 al 7 y muestra el día de la semana con switch.

<details><summary>Ver solución</summary>

```java
String dia = switch (n) {
    case 1 -> "Lunes"; case 2 -> "Martes"; case 3 -> "Miércoles";
    case 4 -> "Jueves"; case 5 -> "Viernes"; case 6 -> "Sábado";
    case 7 -> "Domingo"; default -> "No válido";
};
```

</details>

2. ¿Qué pasa en un switch clásico (con dos puntos) si olvidas el break?

<details><summary>Ver solución</summary>

Se ejecutan también los case siguientes (fall-through) hasta encontrar un break.

</details>

3. Lee el número del mes y di cuántos días tiene (febrero 28).

<details><summary>Ver solución</summary>

Agrupa en el switch: case 1, 3, 5, 7, 8, 10, 12 → 31; case 4, 6, 9, 11 → 30; case 2 → 28.

</details>

### Intermedio

4. Lee una letra y di si es vocal o consonante usando switch.

<details><summary>Ver solución</summary>

```java
switch (Character.toLowerCase(c)) {
    case 'a', 'e', 'i', 'o', 'u' -> System.out.println("Vocal");
    default -> System.out.println(Character.isLetter(c) ? "Consonante" : "No es letra");
}
```

</details>

5. Calcula el valor de la energía: estrato 1 y 2 tienen 50 % y 40 % de subsidio, estrato 3 15 %, 4 nada, 5 y 6 pagan 20 % de contribución.

<details><summary>Ver solución</summary>

```java
double factor = switch (estrato) {
    case 1 -> 0.5; case 2 -> 0.6; case 3 -> 0.85; case 4 -> 1.0;
    case 5, 6 -> 1.2; default -> throw new IllegalArgumentException();
};
double pagar = consumo * tarifa * factor;
```

</details>

6. Convierte una nota numérica a letra: 4.5–5 A, 4–4.4 B, 3.5–3.9 C, 3–3.4 D, menos de 3 F.

<details><summary>Ver solución</summary>

Usa if-else if en orden descendente: if (n >= 4.5) A; else if (n >= 4) B; …

</details>

### Avanzado

7. Escribe un menú de cajero completo (saldo, depositar, retirar, salir) que valide fondos insuficientes y valores negativos.

<details><summary>Ver solución</summary>

Usa un switch dentro de un ciclo do-while (lo verás en la semana 7): la opción 4 termina; retirar valida `valor > 0 && valor <= saldo`.

</details>

8. Lee una fecha y muestra la fecha del día siguiente (considera fin de mes y fin de año, y años bisiestos).

<details><summary>Ver solución</summary>

Calcula los días del mes con switch; si d  12, m = 1 y a++.

</details>

## Taller en clase

1. Programa que lea el número de un mes y muestre cuántos días tiene (usa switch y considera febrero en año bisiesto).
2. Menú de conversión de unidades: metros a pies, kilos a libras, Celsius a Fahrenheit.
3. Valida una fecha (día, mes, año) y di si es correcta.
4. Reescribe con switch con flecha un programa de la semana 5 que use una cadena de else if sobre valores fijos.

## Reto de la semana

Juego de piedra, papel o tijera contra el computador (usa `Math.random()`) con todas las combinaciones resueltas con switch anidado o condiciones compuestas.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo. Supletorios del parcial 1 para quienes tengan permiso.

## Lectura

Liang (2012), secciones 3.1 a 3.13.

## Videos y recursos

- [Buscar en YouTube: switch java tutorial español](https://www.youtube.com/results?search_query=switch+java+tutorial+español)
- [Buscar en YouTube: validacion de datos java scanner](https://www.youtube.com/results?search_query=validacion+de+datos+java+scanner)
- [Buscar en YouTube: switch java ejemplos](https://www.youtube.com/results?search_query=switch+java+ejemplos)
- [Buscar en YouTube: condicionales anidados java ejercicios](https://www.youtube.com/results?search_query=condicionales+anidados+java+ejercicios)
