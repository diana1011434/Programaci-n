# Semana 3: Operadores, casting, IDE y entrada/salida

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Literales, operadores y precedencia; instalar y usar el IDE; leer datos con Scanner.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-3

## Objetivos

- Evaluar expresiones respetando la precedencia de operadores.
- Diferenciar casting implícito y explícito.
- Leer datos del teclado con `Scanner` y mostrar resultados con formato.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Instalación verificada: JDK y Eclipse/NetBeans |
| 40 min | Operadores aritméticos, relacionales y lógicos; precedencia |
| 50 min | Laboratorio de operadores y prueba de escritorio |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso: ¿cuánto da 17 / 5 en Java? |
| 35 min | Scanner, printf y casting |
| 60 min | Taller de programas E-P-S |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Calculadoras de nómina:** Una app de nómina usa operadores aritméticos para salario, horas extra y descuentos de salud y pensión; un error de precedencia cambia el pago de toda la empresa.
- **Conversión de unidades:** Las apps de cocina o de viaje convierten grados, monedas y medidas: lectura de datos, operación y salida con formato.
- **Formularios web:** Lo que escribes en un formulario llega como texto; el programa debe convertirlo (casting o parseo) a número antes de operar.

## Material de clase

- [Identificadores en Java: el ADN del código](../../material/semana-03/identificadores-en-java.pdf) (PDF, 1.8 MB)
- [De los planos al código: tipos, operadores y transformación](../../material/semana-03/tipos-y-operadores.pdf) (PDF, 2.2 MB)
- [Laboratorio práctico: de la salida a la lógica matemática](../../material/semana-03/laboratorio-salida-y-logica.pdf) (PDF, 2.0 MB)

## Programa completo en Java: Calculadora de operadores

Escribe dos números enteros y obtén el resultado de todos los operadores de Java: aritméticos, residuo, relacionales y lógicos. Muestra la diferencia entre división entera y real, y el efecto del casting y la precedencia.

![Calculadora de operadores](../../java/semana-03/CalculadoraOperadores.png)

Código: [CalculadoraOperadores.java](../../java/semana-03/CalculadoraOperadores.java)

Para ejecutarlo: `java CalculadoraOperadores.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega los operadores de asignación compuesta (+=, -=, *=, /=) y muestra el valor de la variable después de cada uno.
2. Agrega una sección con Math.pow, Math.sqrt y Math.abs.
3. Detecta si el resultado de a * b se desborda usando Math.multiplyExact y atrapando la excepción.
4. Cambia los campos para aceptar números double y compara los resultados.

## Explicación

### Operadores

Aritméticos `+ - * / %`; relacionales `== != < > <= >=`; lógicos `&& || !`; asignación `= += -= *= /=`; incremento `++ --`.

### Precedencia

Primero paréntesis, luego `* / %`, después `+ -`, luego relacionales y al final lógicos. A igual precedencia, de izquierda a derecha. **Cuidado:** entre enteros, `/` descarta los decimales: `7 / 2` da 3.

### Casting

Implícito (ensanchamiento): `int` → `double` automáticamente. Explícito (estrechamiento): `(int) 9.7` da 9, se pierde información. Para obtener decimales: `(double) a / b`.

### Entrada con Scanner

`Scanner sc = new Scanner(System.in);` y luego `nextInt()`, `nextDouble()`, `nextLine()`. Ojo: después de `nextInt()` queda un salto de línea pendiente; consúmelo antes de `nextLine()`.

## Diagrama: Precedencia de operadores en Java (de mayor a menor)

Lo de arriba se evalúa primero. Ante la duda, usa paréntesis.

```mermaid
flowchart TD
  A["( ) paréntesis"] --> B["++ -- ! unarios"]
  B --> C["* / %"]
  C --> D["+ -"]
  D --> E["< <= > >="]
  E --> F["== !="]
  F --> G["&&"]
  G --> H["||"]
  H --> I["= += -= asignación"]
```

## Diagrama: Entrada, proceso y salida con Scanner

```mermaid
sequenceDiagram
  participant U as Usuario
  participant P as Programa
  P->>U: Escribe "Grados Celsius:"
  U->>P: Teclea 25
  Note over P: f = c * 9 / 5 + 32
  P->>U: Muestra "77.0 °F"
```

## Programa E-P-S: promedio ponderado

```java
import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Entrada
        System.out.print("Nota corte 1: ");
        double c1 = sc.nextDouble();
        System.out.print("Nota corte 2: ");
        double c2 = sc.nextDouble();
        System.out.print("Nota corte 3: ");
        double c3 = sc.nextDouble();
        // Proceso
        double definitiva = c1 * 0.3 + c2 * 0.3 + c3 * 0.4;
        int notaEntera = (int) definitiva;   // casting explícito
        // Salida
        System.out.printf("Definitiva: %.2f (parte entera %d)%n", definitiva, notaEntera);
        sc.close();
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Conversor de temperatura

Lee una temperatura en grados Celsius y muéstrala en Fahrenheit con un decimal.

```java
import java.util.Scanner;

public class Conversor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Grados Celsius: ");
        double c = sc.nextDouble();
        double f = c * 9 / 5 + 32;
        System.out.printf("%.1f °C = %.1f °F%n", c, f);
    }
}
```

Salida / resultado:

```text
Grados Celsius: 25
25,0 °C = 77,0 °F
```

**Por qué funciona:** printf con %.1f muestra un decimal. La multiplicación y la división se hacen antes de la suma.

### Ejemplo 2: Descomponer segundos

Convierte una cantidad de segundos en horas, minutos y segundos usando / y %.

```java
int total = 7385;
int horas = total / 3600;
int minutos = (total % 3600) / 60;
int segundos = total % 60;
System.out.println(horas + " h " + minutos + " min " + segundos + " s");
```

Salida / resultado:

```text
2 h 3 min 5 s
```

**Por qué funciona:** / entre enteros da el cociente y % el residuo: así se “reparte” el total en unidades.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Evalúa: `5 + 3 * 2`, `(5 + 3) * 2`, `17 % 5`, `17 / 5`, `17.0 / 5`.

<details><summary>Ver solución</summary>

11, 16, 2, 3 y 3.4.

</details>

2. ¿Qué imprime? `int a = 5; a += 3; a *= 2; System.out.println(a);`

<details><summary>Ver solución</summary>

16.

</details>

3. Convierte con casting: el double 9.99 a int. ¿Qué valor queda?

<details><summary>Ver solución</summary>

`(int) 9.99` da 9: el casting trunca, no redondea. Para redondear usa `Math.round(9.99)`.

</details>

4. Escribe la expresión en Java para el área de un triángulo de base b y altura h.

<details><summary>Ver solución</summary>

`double area = b * h / 2.0;`

</details>

### Intermedio

5. Lee dos números enteros y muestra la suma, la resta, el producto, el cociente real y el residuo.

<details><summary>Ver solución</summary>

```java
Scanner sc = new Scanner(System.in);
int a = sc.nextInt(), b = sc.nextInt();
System.out.println("Suma: " + (a + b));
System.out.println("Resta: " + (a - b));
System.out.println("Producto: " + (a * b));
System.out.println("Cociente: " + (double) a / b);
System.out.println("Residuo: " + (a % b));
```

</details>

6. Lee un número de 3 cifras y muestra la suma de sus dígitos (por ejemplo, 482 → 14).

<details><summary>Ver solución</summary>

```java
int n = sc.nextInt();
int c = n / 100, d = (n / 10) % 10, u = n % 10;
System.out.println(c + d + u);
```

</details>

7. Calcula el pago de un empleado: horas trabajadas × valor hora, menos 4 % de salud y 4 % de pensión. Muestra con formato de dos decimales.

<details><summary>Ver solución</summary>

```java
double bruto = horas * valorHora;
double neto = bruto - bruto * 0.04 - bruto * 0.04;
System.out.printf("Neto: $%,.2f%n", neto);
```

</details>

### Avanzado

8. Lee el valor de una compra y calcula cuántos billetes de 50.000, 20.000, 10.000 y monedas de 1.000 se necesitan para pagarla (de mayor a menor).

<details><summary>Ver solución</summary>

```java
int v = sc.nextInt();
int b50 = v / 50000; v %= 50000;
int b20 = v / 20000; v %= 20000;
int b10 = v / 10000; v %= 10000;
int m1 = v / 1000;
System.out.println(b50 + " de 50k, " + b20 + " de 20k, " + b10 + " de 10k, " + m1 + " de 1k");
```

</details>

9. Calcula la distancia entre dos puntos (x1, y1) y (x2, y2) usando Math.sqrt y Math.pow.

<details><summary>Ver solución</summary>

```java
double d = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
```

</details>

## Taller en clase

1. Evalúa a mano y luego verifica en Java: `10 + 4 * 3 % 5`, `(10 + 4) * 3 % 5`, `20 / 3 * 3`, `20 % 3 == 2 && 5 > 7`.
2. Programa que lea una cantidad de segundos y muestre horas, minutos y segundos (usa `/` y `%`).
3. Programa que lea el precio de un producto y la cantidad, y muestre subtotal, IVA del 19 % y total con dos decimales.
4. Programa que convierta grados Celsius a Fahrenheit: F = C × 9/5 + 32. ¿Qué pasa si escribes `9/5` en lugar de `9.0/5`?

## Reto de la semana

Lee un número de 4 cifras y muestra la suma de sus dígitos usando solo `/` y `%`.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2012), secciones 1.6 a 1.8; 2.3, 2.6, 2.9 a 2.11, 2.13 a 2.18; 3.2 y 3.17.

## Videos y recursos

- [Java tutorial para principiantes (Home and Learn)](https://www.homeandlearn.co.uk/java/java.html)
- [Video del parcelador: operadores](https://www.youtube.com/watch?v=Y5QI2IAoIjw)
- [Video del parcelador: Scanner](https://www.youtube.com/watch?v=6WYJLkd3R9M)
- [Buscar en YouTube: operadores aritmeticos java precedencia](https://www.youtube.com/results?search_query=operadores+aritmeticos+java+precedencia)
- [Buscar en YouTube: Scanner java leer datos teclado](https://www.youtube.com/results?search_query=Scanner+java+leer+datos+teclado)
- [Buscar en YouTube: casting en java explicacion](https://www.youtube.com/results?search_query=casting+en+java+explicacion)

## Código en este repositorio

- [Type Casting](../../Type%20Casting)
