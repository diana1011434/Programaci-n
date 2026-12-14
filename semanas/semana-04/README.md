# Semana 4: Modelado de problemas: precondiciones, poscondiciones y métodos

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Especificar antes de programar y dividir el problema en métodos reutilizables.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-4

## Objetivos

- Escribir la especificación de un problema: entradas, salidas, precondición y poscondición.
- Declarar y llamar métodos con parámetros y valor de retorno.
- Diferenciar métodos `void` y métodos que retornan un valor.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Caso: la app de domicilios que cobraba mal |
| 40 min | Abstracción de variables, precondición y poscondición |
| 50 min | Especificar cinco problemas en parejas |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 40 min | Métodos: firma, parámetros, return, ámbito de variables |
| 55 min | Taller: refactorizar programas en métodos |
| 15 min | Quiz |

## Explicación

### Especificación

Antes de codificar: **entradas** (con su tipo), **salidas**, **precondición** (lo que debe cumplirse al iniciar, por ejemplo “el divisor no es cero”) y **poscondición** (lo que garantiza el resultado).

### Abstracción

Quedarse solo con lo relevante. Para calcular el IMC importan peso y estatura, no el color de ojos. Nombrar bien las variables es parte de abstraer.

### Métodos

Un método agrupa instrucciones con un nombre. Firma: `public static double calcularIMC(double peso, double estatura)`. Se llama con argumentos: `calcularIMC(68, 1.70)`. `return` devuelve el resultado y termina el método.

### Ámbito

Las variables declaradas dentro de un método solo existen allí. Los parámetros son copias de los argumentos (paso por valor para primitivos).

## Código de ejemplo

```java
public class Salud {
    /**
     * Pre: peso > 0 (kg) y estatura > 0 (m)
     * Pos: retorna peso / estatura²
     */
    public static double calcularIMC(double peso, double estatura) {
        return peso / (estatura * estatura);
    }

    public static void mostrarReporte(String nombre, double imc) {   // void: no retorna
        System.out.printf("%s tiene un IMC de %.1f%n", nombre, imc);
    }

    public static void main(String[] args) {
        double imc = calcularIMC(68, 1.70);
        mostrarReporte("Laura", imc);
    }
}
```

## Taller en clase

1. Escribe la especificación completa (E, S, pre, pos) de: área de un triángulo, conversión de pesos a dólares, cálculo de la cuota fija de un préstamo.
2. Implementa `double areaTriangulo(double b, double h)` y pruébala desde `main` con tres casos.
3. Convierte el programa del promedio ponderado de la semana 3 en tres métodos: leer nota, calcular definitiva y mostrar resultado.
4. Escribe un método `boolean esPar(int n)` y úsalo para mostrar si 10 números son pares.

## Reto de la semana

Escribe `double distancia(double x1, double y1, double x2, double y2)` usando `Math.sqrt` y `Math.pow`. Escribe su precondición y poscondición.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2012), capítulo 5. Complementaria: secciones 1.11 y 2.7.

## Videos y recursos

- [Buscar en YouTube: metodos en java parametros y return](https://www.youtube.com/results?search_query=metodos+en+java+parametros+y+return)
- [Clase Math de Java (documentación)](https://docs.oracle.com/javase/8/docs/api/java/lang/Math.html)

## Código en este repositorio

- [FuncionMetodo](../../FuncionMetodo)
- [FuncionesyMetodoSaludas](../../FuncionesyMetodoSaludas)
- [MetodoFunción](../../MetodoFunción)
