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

## Explicación

### Operadores

Aritméticos `+ - * / %`; relacionales `== != < > <= >=`; lógicos `&& || !`; asignación `= += -= *= /=`; incremento `++ --`.

### Precedencia

Primero paréntesis, luego `* / %`, después `+ -`, luego relacionales y al final lógicos. A igual precedencia, de izquierda a derecha. **Cuidado:** entre enteros, `/` descarta los decimales: `7 / 2` da 3.

### Casting

Implícito (ensanchamiento): `int` → `double` automáticamente. Explícito (estrechamiento): `(int) 9.7` da 9, se pierde información. Para obtener decimales: `(double) a / b`.

### Entrada con Scanner

`Scanner sc = new Scanner(System.in);` y luego `nextInt()`, `nextDouble()`, `nextLine()`. Ojo: después de `nextInt()` queda un salto de línea pendiente; consúmelo antes de `nextLine()`.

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

## Código en este repositorio

- [Type Casting](../../Type%20Casting)
