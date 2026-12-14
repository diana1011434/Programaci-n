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

## Explicación

### Árbol de decisión

Representa cada pregunta como un nodo y cada respuesta como una rama. Ayuda a no olvidar casos antes de escribir los `if`.

### if / else

`if (condición) { ... } else { ... }`. La condición es una expresión `boolean`. Usa siempre llaves, aunque haya una sola instrucción: evita errores difíciles de ver.

### Cadena else if

Se evalúa de arriba a abajo y se ejecuta **solo la primera** rama verdadera. Por eso el orden importa: de la condición más restrictiva a la más general.

### Condiciones compuestas

`&&` (y) es verdadera solo si ambas lo son; `||` (o) si al menos una lo es; `!` niega. Java usa evaluación en cortocircuito: en `b != 0 && a / b > 2` nunca divide por cero.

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
