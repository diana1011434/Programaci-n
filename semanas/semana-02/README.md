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

## ¿Dónde se usa esto?

- **Apps bancarias:** El saldo de tu cuenta no se guarda en un `int`: con millones de usuarios y centavos se usan tipos exactos como `BigDecimal`. Escoger mal el tipo produce errores de redondeo que cuestan dinero.
- **Videojuegos:** Un juego guarda la vida del personaje en un `int`, la posición en `double` y si está vivo en un `boolean`. El famoso error del “nivel 256” de un juego clásico fue un desbordamiento de tipo.
- **Sensores y IoT:** Un sensor de temperatura envía valores decimales; el programa del microcontrolador debe escoger tipos pequeños (byte, short) porque la memoria es muy limitada.

## Material de clase

- [Introducción al lenguaje Java](../../material/semana-02/introduccion-a-java.pdf) (PDF, 1.9 MB)
- [¿Tipos de datos?](../../material/semana-02/tipos-de-datos.pdf) (PDF, 3.0 MB)
- [Video: tipos de datos en Java](../../material/semana-02/tipos-de-datos-en-java.mp4) (video, 22.1 MB)
- [Descargar Java (JDK 21 LTS, Eclipse Temurin)](https://adoptium.net/es/temurin/releases/?version=21) (enlace oficial)
- [Descargar Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/packages/) (enlace oficial)
- [Descargar Apache NetBeans](https://netbeans.apache.org/front/main/download/) (enlace oficial)
- [Compilador de Java en línea (sin instalar nada)](https://onecompiler.com/java) (enlace oficial)

## Programa completo en Java: Los tipos primitivos por dentro

Escribe un número entero y observa cómo lo guarda cada tipo primitivo de Java: cuántos bytes ocupa, su rango y qué valor queda cuando el número no cabe (desbordamiento).

![Los tipos primitivos por dentro](../../java/semana-02/TiposDeDatos.png)

Código: [TiposDeDatos.java](../../java/semana-02/TiposDeDatos.java)

Para ejecutarlo: `java TiposDeDatos.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Prueba 128, 32768 y 3.000.000.000 y explica por qué byte, short e int muestran valores negativos.
2. Agrega una columna con la representación en binario usando Long.toBinaryString.
3. Agrega el tipo boolean y explica por qué no se puede convertir un número a boolean.
4. Permite escribir números decimales y muestra qué hace el casting a int.

## Explicación

### Lenguajes de alto y bajo nivel

El procesador solo entiende lenguaje de máquina (ceros y unos). Los lenguajes de alto nivel como Java son más cercanos al lenguaje humano y necesitan traducción.

### Compilación en Java

`javac Saludo.java` traduce el código fuente a **bytecode** (`Saludo.class`). Luego `java Saludo` lo ejecuta la **Máquina Virtual de Java (JVM)**. Por eso Java es portable: el mismo bytecode corre en Windows, Linux o Mac.

### Tipos primitivos

Enteros: `byte`, `short`, `int`, `long`. Decimales: `float`, `double`. Carácter: `char`. Lógico: `boolean`. `String` NO es primitivo: es una clase.

### Variables

Una variable es un espacio en memoria con **tipo**, **nombre** y **valor**. Reglas: empieza por letra, sin espacios, sensible a mayúsculas. Convención camelCase: `precioUnitario`. Las constantes usan `final` y MAYÚSCULAS.

## Diagrama: Cómo se ejecuta un programa en Java

Escribe una vez, ejecuta en cualquier parte: el mismo bytecode corre en cualquier sistema con JVM.

```mermaid
flowchart LR
  A["Hola.java<br>código fuente"] -->|"javac compila"| B["Hola.class<br>bytecode"]
  B -->|"java ejecuta"| C["JVM<br>máquina virtual"]
  C --> W["Windows"]
  C --> L["Linux"]
  C --> M["macOS"]
```

## Diagrama: Tipos de datos en Java

```mermaid
flowchart TD
  T["Tipos de datos"] --> P["Primitivos"]
  T --> R["Referencia"]
  P --> E["Enteros: byte, short, int, long"]
  P --> D["Decimales: float, double"]
  P --> C["Carácter: char"]
  P --> B["Lógico: boolean"]
  R --> S["String"]
  R --> A["Arreglos"]
  R --> O["Objetos de clases"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Declarar variables del tipo correcto

Declara las variables de un estudiante: código, nombre, edad, promedio, si está matriculado y la inicial del programa.

```java
public class Estudiante {
    public static void main(String[] args) {
        long codigo = 2027101234L;   // muy grande para int
        String nombre = "Laura Gómez";
        int edad = 19;
        double promedio = 4.25;
        boolean matriculado = true;
        char programa = 'S';          // S = Sistemas
        System.out.println(nombre + " (" + codigo + ") - " + edad + " años");
        System.out.println("Promedio: " + promedio + " | Matriculado: " + matriculado + " | Programa: " + programa);
    }
}
```

Salida / resultado:

```text
Laura Gómez (2027101234) - 19 años
Promedio: 4.25 | Matriculado: true | Programa: S
```

**Por qué funciona:** el código tiene 10 dígitos y supera el máximo de int (2.147.483.647), por eso se usa long con la L al final.

### Ejemplo 2: Desbordamiento de un int

¿Qué pasa si sumamos 1 al máximo valor de un int?

```java
int max = Integer.MAX_VALUE;
System.out.println(max);
System.out.println(max + 1);
long seguro = (long) max + 1;
System.out.println(seguro);
```

Salida / resultado:

```text
2147483647
-2147483648
2147483648
```

**Por qué funciona:** el int tiene 32 bits; al pasarse “da la vuelta” al valor más negativo. Convertir a long antes de sumar evita el error.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. ¿Qué tipo usarías para: número de hermanos, estatura en metros, si tiene carro, la letra de la talla y el número de cédula?

<details><summary>Ver solución</summary>

int, double, boolean, char y long (o String si tiene ceros a la izquierda o no se opera).

</details>

2. ¿Cuál es la diferencia entre un lenguaje compilado y uno interpretado? ¿Dónde queda Java?

<details><summary>Ver solución</summary>

El compilado se traduce completo antes de ejecutarse (C); el interpretado se traduce línea por línea al ejecutarse (Python). Java es híbrido: se compila a bytecode y la JVM lo interpreta y optimiza (JIT).

</details>

3. Corrige: `int precio = 12.500;` y `char letra = "A";`

<details><summary>Ver solución</summary>

`double precio = 12500;` (en Java el punto es decimal, no separador de miles) y `char letra = 'A';` (char va con comillas simples).

</details>

4. ¿Qué valor queda en `x`? `int x = 7 / 2;`

<details><summary>Ver solución</summary>

3. La división entre enteros descarta la parte decimal.

</details>

### Intermedio

5. Escribe un programa que declare tu nombre, edad y estatura y los muestre en una sola línea.

<details><summary>Ver solución</summary>

```java
String nombre = "Andrés";
int edad = 20;
double estatura = 1.74;
System.out.println(nombre + " tiene " + edad + " años y mide " + estatura + " m");
```

</details>

6. Muestra el valor mínimo y máximo de byte, short, int y long usando las constantes de Java.

<details><summary>Ver solución</summary>

```java
System.out.println(Byte.MIN_VALUE + " a " + Byte.MAX_VALUE);
System.out.println(Short.MIN_VALUE + " a " + Short.MAX_VALUE);
System.out.println(Integer.MIN_VALUE + " a " + Integer.MAX_VALUE);
System.out.println(Long.MIN_VALUE + " a " + Long.MAX_VALUE);
```

</details>

7. ¿Por qué `System.out.println(0.1 + 0.2);` no muestra exactamente 0.3?

<details><summary>Ver solución</summary>

Porque double guarda los números en binario y 0.1 no tiene representación exacta. Muestra 0.30000000000000004. Para dinero se usa BigDecimal.

</details>

### Avanzado

8. Calcula cuántos segundos tiene un año (365 días) y cuántos milisegundos. ¿Cabe en un int?

<details><summary>Ver solución</summary>

Segundos: 31.536.000 (cabe en int). Milisegundos: 31.536.000.000 (no cabe; usa long).

```java
long segundos = 365L * 24 * 60 * 60;
long ms = segundos * 1000;
System.out.println(segundos + " s, " + ms + " ms");
```

</details>

9. Investiga y explica qué hace el compilador JIT de la JVM y por qué Java suele ser más rápido que un intérprete puro.

<details><summary>Ver solución</summary>

El JIT (Just-In-Time) detecta las partes del bytecode que se ejecutan muchas veces y las compila a código de máquina nativo mientras el programa corre, así esas partes se ejecutan a velocidad nativa.

</details>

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
- [Buscar en YouTube: tipos de datos primitivos java explicacion](https://www.youtube.com/results?search_query=tipos+de+datos+primitivos+java+explicacion)
- [Buscar en YouTube: como funciona la JVM bytecode javac](https://www.youtube.com/results?search_query=como+funciona+la+JVM+bytecode+javac)
