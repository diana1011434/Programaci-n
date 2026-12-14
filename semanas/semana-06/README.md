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

## Explicación

### Anidar con cuidado

Un `if` dentro de otro sirve cuando la segunda pregunta solo tiene sentido si la primera fue verdadera. Más de tres niveles suele indicar que conviene un método o una condición compuesta.

### switch

Compara una variable (`int`, `char`, `String`, enum) con valores fijos. Sin `break` la ejecución “cae” al siguiente caso. `default` atiende lo no previsto.

### switch con flecha (Java 14+)

`case 1 -> ...` no necesita `break` y puede devolver un valor: `String dia = switch (n) { case 1 -> "Lunes"; default -> "?"; };`

### Validación

Nunca confíes en los datos: verifica rangos (una nota entre 0 y 5), formatos y casos especiales antes de procesar. Un buen programa avisa con un mensaje claro.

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
