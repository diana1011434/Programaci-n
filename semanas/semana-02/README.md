# Semana 2: Lenguajes, compilación y tipos de datos

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Cómo pasa tu código a instrucciones de máquina, y qué tipos de datos primitivos tiene Java.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-2

## Objetivos

- Explicar el proceso de compilación y ejecución en Java (código fuente, bytecode, JVM).
- Reconocer los ocho tipos primitivos de Java y su rango.
- Declarar e inicializar variables con nombres adecuados.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Activación: ¿cómo entiende el computador lo que escribo? |
| 40 min | Compilador vs. intérprete; javac, bytecode y JVM |
| 45 min | Práctica: compilar y ejecutar desde la terminal |
| 20 min | Errores de compilación comunes |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso con preguntas rápidas |
| 35 min | Tipos primitivos, variables y constantes |
| 55 min | Taller: declarar variables para casos reales |
| 15 min | Quiz |

## Explicación

### Lenguajes de alto y bajo nivel

El procesador solo entiende lenguaje de máquina (ceros y unos). Los lenguajes de alto nivel como Java son más cercanos al lenguaje humano y necesitan traducción.

### Compilación en Java

`javac Saludo.java` traduce el código fuente a **bytecode** (`Saludo.class`). Luego `java Saludo` lo ejecuta la **Máquina Virtual de Java (JVM)**. Por eso Java es portable: el mismo bytecode corre en Windows, Linux o Mac.

### Tipos primitivos

Enteros: `byte`, `short`, `int`, `long`. Decimales: `float`, `double`. Carácter: `char`. Lógico: `boolean`. `String` NO es primitivo: es una clase.

### Variables

Una variable es un espacio en memoria con **tipo**, **nombre** y **valor**. Reglas: empieza por letra, sin espacios, sensible a mayúsculas. Convención camelCase: `precioUnitario`. Las constantes usan `final` y MAYÚSCULAS.

## Código de ejemplo

```java
public class Variables {
    public static void main(String[] args) {
        final double IVA = 0.19;          // constante
        int cantidad = 3;                 // entero
        double precioUnitario = 45900.5;  // decimal
        char talla = 'M';                 // un carácter
        boolean enOferta = true;          // lógico
        String producto = "Camiseta";     // clase, no primitivo
        long poblacionMundial = 8_100_000_000L;

        System.out.println(producto + " talla " + talla);
        System.out.println("Cantidad: " + cantidad + ", en oferta: " + enOferta);
    }
}
```

## Taller en clase

1. Compila y ejecuta el programa `Variables` desde la terminal con `javac` y `java`. Toma captura.
2. Para cada dato escoge el tipo más adecuado y justifica: edad, estatura, número de cédula, inicial del nombre, ¿es mayor de edad?, saldo bancario, población de Colombia.
3. Corrige los errores: `int 2numero = 5;` · `double precio = 12,5;` · `char letra = "a";` · `boolean activo = "true";`
4. Escribe un programa que declare tus datos personales (nombre, edad, estatura, programa) y los muestre en pantalla.

## Reto de la semana

Investiga qué pasa si sumas 1 a una variable `int` que vale 2147483647. Pruébalo y explica el resultado (desbordamiento).

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2012), sección 1.3.

## Videos y recursos

- [Video del parcelador: compilación](https://www.youtube.com/watch?v=1p-vlHCVEog)
- [Video del parcelador: tipos de datos](https://www.youtube.com/watch?v=-WNkBkIE560)
- [Video del parcelador: variables](https://www.youtube.com/watch?v=KsKWwtBJjGw)
- [Documentación oficial de Java](https://docs.oracle.com/en/java/)
