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

## ¿Dónde se usa esto?

- **Funciones de una app:** Cada botón de una app llama a un método: “calcularEnvío”, “aplicarDescuento”. Dividir el problema en métodos permite que varias personas programen a la vez.
- **Contratos en el software:** Una precondición dice qué debe cumplirse antes de usar un método (el peso debe ser positivo) y una poscondición qué garantiza al terminar. Así trabajan los equipos profesionales.
- **Librerías:** Cuando usas `Math.sqrt` no sabes cómo está hecho por dentro: solo conoces su contrato (recibe un número no negativo y devuelve su raíz).

## Material de clase

- [Casos de uso: modelado, métodos y condicionales](../../material/semana-04/casos-de-uso-modelado.pdf) (PDF, 0.3 MB)

## Programa completo en Java: Liquidador de nómina con métodos

Liquida la nómina de un empleado: cada cálculo (hora extra, auxilio de transporte, salud, pensión, neto) es un método independiente, y las precondiciones se validan antes de calcular. Si una no se cumple, el programa lo explica.

![Liquidador de nómina con métodos](../../java/semana-04/NominaMetodos.png)

Código: [NominaMetodos.java](../../java/semana-04/NominaMetodos.java)

Para ejecutarlo: `java NominaMetodos.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega el método recargoNocturno(salario, horas) con un recargo del 35 %.
2. Agrega la deducción de fondo de solidaridad (1 %) para salarios de 4 o más salarios mínimos.
3. Escribe la precondición y la poscondición de cada método como comentario y valídalas.
4. Permite liquidar a varios empleados y muestra el total de la nómina.

## Explicación

### Especificación

Antes de codificar: **entradas** (con su tipo), **salidas**, **precondición** (lo que debe cumplirse al iniciar, por ejemplo “el divisor no es cero”) y **poscondición** (lo que garantiza el resultado).

### Abstracción

Quedarse solo con lo relevante. Para calcular el IMC importan peso y estatura, no el color de ojos. Nombrar bien las variables es parte de abstraer.

### Métodos

Un método agrupa instrucciones con un nombre. Firma: `public static double calcularIMC(double peso, double estatura)`. Se llama con argumentos: `calcularIMC(68, 1.70)`. `return` devuelve el resultado y termina el método.

### Ámbito

Las variables declaradas dentro de un método solo existen allí. Los parámetros son copias de los argumentos (paso por valor para primitivos).

## Diagrama: Llamada a un método

El método recibe parámetros, hace su trabajo y devuelve un resultado a quien lo llamó.

```mermaid
sequenceDiagram
  participant M as main
  participant C as calcularIMC
  M->>C: calcularIMC(70, 1.75)
  Note over C: Precondición: peso > 0 y estatura > 0
  C-->>M: devuelve 22.86
  Note over M: Poscondición: el IMC es mayor que 0
  M->>M: println(clasificar(22.86))
```

## Diagrama: Descomposición del problema

```mermaid
flowchart TD
  P["Sistema de notas"] --> L["leerNotas()"]
  P --> C["calcularDefinitiva()"]
  P --> E["estado(definitiva)"]
  P --> M["mostrarReporte()"]
  C --> C1["promedioCorte(n1, n2, n3)"]
```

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

## Ejemplos resueltos

### Ejemplo 1: Método con precondición y poscondición

Escribe un método que calcule el índice de masa corporal y otro que lo clasifique.

```java
public class Salud {
    /** Pre: peso > 0 y estatura > 0.  Pos: devuelve peso / estatura². */
    static double imc(double peso, double estatura) {
        if (peso <= 0 || estatura <= 0)
            throw new IllegalArgumentException("Peso y estatura deben ser positivos");
        return peso / (estatura * estatura);
    }
    static String clasificar(double imc) {
        if (imc < 18.5) return "Bajo peso";
        if (imc < 25)   return "Normal";
        if (imc < 30)   return "Sobrepeso";
        return "Obesidad";
    }
    public static void main(String[] args) {
        double v = imc(70, 1.75);
        System.out.printf("IMC: %.2f (%s)%n", v, clasificar(v));
    }
}
```

Salida / resultado:

```text
IMC: 22,86 (Normal)
```

**Por qué funciona:** cada método hace una sola cosa. Si alguien lo llama con datos inválidos, la precondición lo detecta de inmediato.

### Ejemplo 2: Definitiva del semestre

Los cortes valen 30 %, 30 % y 40 %. Modela el problema con un método.

```java
static double definitiva(double c1, double c2, double c3) {
    return c1 * 0.30 + c2 * 0.30 + c3 * 0.40;
}
// definitiva(3.5, 4.0, 4.2) -> 3.93
```

Salida / resultado:

```text
3.93
```

## Ejercicios de práctica (8)

Intenta cada uno antes de abrir la solución.

### Básico

1. Escribe la firma (encabezado) de un método que reciba el radio y devuelva el área del círculo.

<details><summary>Ver solución</summary>

`static double areaCirculo(double radio)`

</details>

2. ¿Cuál es la precondición de un método que calcula la raíz cuadrada?

<details><summary>Ver solución</summary>

Que el número sea mayor o igual a cero.

</details>

3. ¿Qué diferencia hay entre un método `void` y uno que devuelve `int`?

<details><summary>Ver solución</summary>

El void hace algo (por ejemplo imprimir) pero no devuelve valor; el int devuelve un entero con return que se puede usar en una expresión.

</details>

### Intermedio

4. Escribe un método `esPar(int n)` que devuelva true si n es par.

<details><summary>Ver solución</summary>

```java
static boolean esPar(int n) {
    return n % 2 == 0;
}
```

</details>

5. Escribe un método que convierta minutos a texto “h:mm” (por ejemplo, 135 → “2:15”).

<details><summary>Ver solución</summary>

```java
static String aHoras(int minutos) {
    return (minutos / 60) + ":" + String.format("%02d", minutos % 60);
}
```

</details>

6. Escribe `mayor(int a, int b, int c)` reutilizando `Math.max`.

<details><summary>Ver solución</summary>

```java
static int mayor(int a, int b, int c) {
    return Math.max(a, Math.max(b, c));
}
```

</details>

### Avanzado

7. Modela una tienda: método para subtotal, para descuento (10 % si la compra supera 200.000) y para total. Escribe pre y poscondiciones de cada uno.

<details><summary>Ver solución</summary>

```java
/** Pre: precio > 0, cantidad > 0. Pos: precio * cantidad */
static double subtotal(double precio, int cantidad) { return precio * cantidad; }
/** Pre: sub >= 0. Pos: 10 % si sub > 200000, si no 0 */
static double descuento(double sub) { return sub > 200000 ? sub * 0.10 : 0; }
/** Pos: total = sub - descuento */
static double total(double precio, int cantidad) {
    double s = subtotal(precio, cantidad);
    return s - descuento(s);
}
```

</details>

8. Escribe un método que reciba una fecha (día, mes, año) y diga si es válida, considerando años bisiestos.

<details><summary>Ver solución</summary>

```java
static boolean bisiesto(int a) { return a % 4 == 0 && a % 100 != 0 || a % 400 == 0; }
static boolean fechaValida(int d, int m, int a) {
    if (m < 1 || m > 12 || d < 1) return false;
    int[] dias = {31, bisiesto(a) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    return d <= dias[m - 1];
}
```

</details>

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
- [Buscar en YouTube: metodos en java parametros return](https://www.youtube.com/results?search_query=metodos+en+java+parametros+return)
- [Buscar en YouTube: precondiciones y postcondiciones programacion](https://www.youtube.com/results?search_query=precondiciones+y+postcondiciones+programacion)

## Código en este repositorio

- [FuncionMetodo](../../FuncionMetodo)
- [FuncionesyMetodoSaludas](../../FuncionesyMetodoSaludas)
- [MetodoFunción](../../MetodoFunción)
