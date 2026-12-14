# Semana 5: Árboles de decisión e instrucciones condicionales

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> if, if-else y operadores lógicos para que el programa tome decisiones.

**Parcial 1 · Entrega 1 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-5

## Objetivos

- Representar decisiones con árboles de decisión.
- Usar `if`, `if-else` e `if-else if` con condiciones compuestas.
- Demostrar lo aprendido en el primer parcial y en la entrega 1 del proyecto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Árbol de decisión: ¿me alcanza para el almuerzo? |
| 35 min | if, if-else, else if; operadores lógicos y tablas de verdad |
| 55 min | Laboratorio: recorrer la cadena de condiciones |
| 15 min | Repaso para el parcial |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso dirigido: dudas de los temas del corte |
| 90 min | Parcial individual escrito y en computador |
| 15 min | Cierre: qué venía en el parcial y cómo se califica |

## ¿Dónde se usa esto?

- **Aprobación de créditos:** Un banco aprueba o niega un crédito con condiciones: ingresos, historial, edad. Son árboles de decisión escritos con if-else.
- **Semáforos inteligentes:** El controlador decide el color según sensores: si hay carros esperando y pasó el tiempo mínimo, cambia a verde.
- **Notas en el aula virtual:** La plataforma muestra “Aprobado” o “Reprobado” comparando la definitiva con 3.0.

## Material de clase

- [Entradas, operaciones y estructuras de decisión](../../material/semana-05/entradas-y-decisiones.pdf) (PDF, 2.1 MB)
- [Árboles de decisión](../../material/semana-05/arboles-de-decision.pdf) (PDF, 3.8 MB)

## Programa completo en Java: Árbol de decisión del IMC

Mueve los controles de peso y estatura: el programa calcula el índice de masa corporal y lo clasifica con if / else if / else. El árbol de decisión se dibuja y se resalta el camino que tomó el programa y la línea de código que se ejecutó.

![Árbol de decisión del IMC](../../java/semana-05/SemaforoIMC.png)

Código: [SemaforoIMC.java](../../java/semana-05/SemaforoIMC.java)

Para ejecutarlo: `java SemaforoIMC.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega la categoría "Obesidad grado II" para un IMC de 35 o más.
2. Muestra cuántos kilos debería bajar o subir la persona para llegar al rango normal.
3. Cambia el árbol para que primero pregunte si el IMC es menor que 25 y compara cuántas preguntas se hacen.
4. Agrega un campo de edad y da un mensaje distinto para menores de 18 años.

## Explicación

### Árbol de decisión

Representa cada pregunta como un nodo y cada respuesta como una rama. Ayuda a no olvidar casos antes de escribir los `if`.

### if / else

`if (condición) { ... } else { ... }`. La condición es una expresión `boolean`. Usa siempre llaves, aunque haya una sola instrucción: evita errores difíciles de ver.

### Cadena else if

Se evalúa de arriba a abajo y se ejecuta **solo la primera** rama verdadera. Por eso el orden importa: de la condición más restrictiva a la más general.

### Condiciones compuestas

`&&` (y) es verdadera solo si ambas lo son; `||` (o) si al menos una lo es; `!` niega. Java usa evaluación en cortocircuito: en `b != 0 && a / b > 2` nunca divide por cero.

## Diagrama: Árbol de decisión: estado de un estudiante

```mermaid
flowchart TD
  A[/"Leer definitiva"/] --> B{"def ≥ 3.0"}
  B -- Sí --> C{"def ≥ 4.5"}
  C -- Sí --> D[/"Aprobado con excelencia"/]
  C -- No --> E[/"Aprobado"/]
  B -- No --> F{"def ≥ 2.5"}
  F -- Sí --> G[/"Puede habilitar"/]
  F -- No --> H[/"Reprobado"/]
```

## Código de ejemplo

```java
import java.util.Scanner;

public class Matricula {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Promedio acumulado: ");
        double prom = sc.nextDouble();
        System.out.print("Estrato: ");
        int estrato = sc.nextInt();

        double descuento;
        if (prom >= 4.5 && estrato <= 3) {
            descuento = 0.50;
        } else if (prom >= 4.5 || estrato <= 2) {
            descuento = 0.25;
        } else if (prom >= 4.0) {
            descuento = 0.10;
        } else {
            descuento = 0;
        }
        System.out.printf("Descuento en matrícula: %.0f%%%n", descuento * 100);
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Año bisiesto

Un año es bisiesto si es divisible por 4 pero no por 100, o si es divisible por 400.

```java
int anio = 2028;
if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0)
    System.out.println(anio + " es bisiesto");
else
    System.out.println(anio + " no es bisiesto");
```

Salida / resultado:

```text
2028 es bisiesto
```

**Por qué funciona:** la condición compuesta une con && (y) y || (o). Pruébala con 1900 (no) y 2000 (sí).

### Ejemplo 2: Tarifa de transporte

Menores de 5 años no pagan, estudiantes pagan 1.800, adultos mayores 1.500 y el resto 2.950.

```java
static int tarifa(int edad, boolean estudiante) {
    if (edad < 5) return 0;
    if (edad >= 62) return 1500;
    if (estudiante) return 1800;
    return 2950;
}
```

Salida / resultado:

```text
tarifa(70, false) = 1500
tarifa(20, true) = 1800
```

**Por qué funciona:** el orden de los if importa: primero los casos más específicos.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Lee un número y di si es positivo, negativo o cero.

<details><summary>Ver solución</summary>

```java
if (n > 0) System.out.println("Positivo");
else if (n < 0) System.out.println("Negativo");
else System.out.println("Cero");
```

</details>

2. ¿Qué imprime? `int x = 7; if (x > 5 && x < 10) System.out.println("A"); else System.out.println("B");`

<details><summary>Ver solución</summary>

A.

</details>

3. Lee dos números y muestra el mayor (sin usar Math.max).

<details><summary>Ver solución</summary>

```java
if (a > b) System.out.println(a);
else System.out.println(b);
```

</details>

4. Escribe la condición: “la nota está entre 0 y 5, incluidos”.

<details><summary>Ver solución</summary>

`nota >= 0 && nota <= 5`

</details>

### Intermedio

5. Lee tres lados y di si forman un triángulo (la suma de dos lados siempre debe ser mayor que el tercero).

<details><summary>Ver solución</summary>

```java
boolean ok = a + b > c && a + c > b && b + c > a;
System.out.println(ok ? "Sí es triángulo" : "No es triángulo");
```

</details>

6. Calcula el valor del recibo de agua: hasta 20 m³ a 2.500 el m³, el exceso a 4.000.

<details><summary>Ver solución</summary>

```java
double valor = m3 <= 20 ? m3 * 2500 : 20 * 2500 + (m3 - 20) * 4000;
```

</details>

7. Lee el peso y la estatura, calcula el IMC y clasifícalo (bajo, normal, sobrepeso, obesidad).

<details><summary>Ver solución</summary>

Usa los límites 18.5, 25 y 30 con if-else if en orden ascendente (ver ejemplo de la semana 4).

</details>

### Avanzado

8. Lee tres números y muéstralos ordenados de menor a mayor usando solo condicionales.

<details><summary>Ver solución</summary>

```java
if (a > b) { int t = a; a = b; b = t; }
if (b > c) { int t = b; b = c; c = t; }
if (a > b) { int t = a; a = b; b = t; }
System.out.println(a + " " + b + " " + c);
```

</details>

9. Resuelve la ecuación cuadrática ax² + bx + c = 0 considerando discriminante positivo, cero y negativo.

<details><summary>Ver solución</summary>

```java
double d = b * b - 4 * a * c;
if (d > 0) {
    System.out.println((-b + Math.sqrt(d)) / (2 * a) + " y " + (-b - Math.sqrt(d)) / (2 * a));
} else if (d == 0) {
    System.out.println("Raíz doble: " + (-b / (2 * a)));
} else {
    System.out.println("No tiene raíces reales");
}
```

</details>

## Taller en clase

1. Dibuja el árbol de decisión y programa: dado un año, decir si es bisiesto (divisible por 4 y no por 100, o divisible por 400).
2. Lee tres lados y clasifica el triángulo: equilátero, isósceles, escaleno o “no es triángulo”.
3. Calcula la tarifa de un parqueadero: primera hora $3.000; cada hora adicional $2.500; más de 10 horas, tarifa plana de $25.000.
4. Completa la tabla de verdad de `(a && !b) || c` para las 8 combinaciones.

## Reto de la semana

Programa que reciba una hora (0–23) y un día (1 = lunes … 7 = domingo) y diga si una tienda está abierta: lunes a viernes de 8 a 19, sábado de 9 a 14, domingo cerrada.

## Evidencia de aprendizaje

Parcial del primer corte. Primera entrega del proyecto (sustentación en la sesión 2).

## Lectura

Liang (2012), secciones 3.1 a 3.13.

## Videos y recursos

- [Clase Scanner (documentación)](https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html)
- [Buscar en YouTube: condicionales if else java ejercicios](https://www.youtube.com/results?search_query=condicionales+if+else+java+ejercicios)
- [Buscar en YouTube: if else java ejercicios resueltos](https://www.youtube.com/results?search_query=if+else+java+ejercicios+resueltos)
- [Buscar en YouTube: operadores logicos and or java](https://www.youtube.com/results?search_query=operadores+logicos+and+or+java)
