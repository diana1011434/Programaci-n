# Semana 7: Instrucciones repetitivas: while y do-while

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Repetir mientras se cumpla una condición: contadores, acumuladores y centinelas.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-7

## Objetivos

- Usar `while` y `do-while` y explicar su diferencia.
- Aplicar contadores, acumuladores y valores centinela.
- Hacer pruebas de escritorio de ciclos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Historia: Ada Lovelace y el primer ciclo |
| 40 min | while, do-while; contador, acumulador, bandera |
| 50 min | Laboratorio: prueba de escritorio de ciclos |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 20 min | Ciclos con centinela y validación repetida |
| 75 min | Taller de ciclos |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Validar contraseñas:** Las apps te piden la contraseña “mientras” sea incorrecta, hasta un máximo de intentos.
- **Juegos:** El bucle principal de un videojuego se repite 60 veces por segundo: leer controles, actualizar, dibujar.
- **Ahorro programado:** Calcular en cuántos meses alcanzas una meta de ahorro con interés es un while: se repite hasta llegar a la meta.

## Material de clase

- [Laboratorio: estructuras de control](../../material/semana-07/laboratorio-estructuras-de-control.pdf) (PDF, 0.2 MB)

## Programa completo en Java: Adivina el número

El programa piensa un número del 1 al 100 y tienes 7 intentos para adivinarlo con pistas de "mayor" o "menor". Con el botón del computador, un ciclo do-while lo adivina solo, partiendo el rango por la mitad. Cada intento se dibuja en la recta numérica.

![Adivina el número](../../java/semana-07/AdivinaNumero.png)

Código: [AdivinaNumero.java](../../java/semana-07/AdivinaNumero.java)

Para ejecutarlo: `java AdivinaNumero.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega niveles de dificultad que cambien el rango (1 a 50, 1 a 100, 1 a 1000) y los intentos.
2. Explica por qué el computador nunca necesita más de 7 intentos para 100 números.
3. Guarda el mejor puntaje (menos intentos) mientras el programa esté abierto.
4. Cambia el do-while del computador por un while y verifica que funcione igual.

## Explicación

### while

Evalúa la condición **antes** de cada vuelta. Si es falsa desde el principio, el cuerpo no se ejecuta nunca. Algo dentro del ciclo debe hacer que la condición se vuelva falsa; si no, ciclo infinito.

### do-while

Ejecuta el cuerpo **al menos una vez** y luego evalúa. Ideal para menús y para pedir un dato hasta que sea válido.

### Contador y acumulador

Contador: `c++` (cuenta cuántas veces pasa algo). Acumulador: `suma += x` (va sumando valores). Ambos se inicializan antes del ciclo.

### Centinela

Un valor especial que indica “terminé”, por ejemplo -1 al ingresar notas. El centinela no se procesa como dato.

## Diagrama: Ciclo while

La condición se evalúa ANTES de cada vuelta: un while puede no ejecutarse nunca; un do-while siempre se ejecuta al menos una vez.

```mermaid
flowchart TD
  A["intentos = 0"] --> B{"intentos < 3 y no acertó"}
  B -- Sí --> C[/"Leer clave"/]
  C --> D["intentos = intentos + 1"]
  D --> B
  B -- No --> E{"¿acertó?"}
  E -- Sí --> F[/"Bienvenido"/]
  E -- No --> G[/"Cuenta bloqueada"/]
```

## Código de ejemplo

```java
import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double suma = 0;   // acumulador
        int cantidad = 0;  // contador
        double nota;

        System.out.print("Nota (-1 para terminar): ");
        nota = sc.nextDouble();
        while (nota != -1) {            // centinela
            if (nota >= 0 && nota <= 5) {
                suma += nota;
                cantidad++;
            } else {
                System.out.println("Nota inválida, se ignora");
            }
            System.out.print("Nota (-1 para terminar): ");
            nota = sc.nextDouble();
        }
        if (cantidad > 0) System.out.printf("Promedio: %.2f%n", suma / cantidad);
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Adivina el número

La computadora piensa un número del 1 al 100 y te da pistas hasta que aciertes.

```java
import java.util.Random;
import java.util.Scanner;

public class Adivina {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secreto = new Random().nextInt(100) + 1;
        int intento, veces = 0;
        do {
            System.out.print("Tu número: ");
            intento = sc.nextInt();
            veces++;
            if (intento < secreto) System.out.println("Más alto");
            else if (intento > secreto) System.out.println("Más bajo");
        } while (intento != secreto);
        System.out.println("¡Acertaste en " + veces + " intentos!");
    }
}
```

Salida / resultado:

```text
Tu número: 50
Más alto
Tu número: 75
Más bajo
Tu número: 62
¡Acertaste en 3 intentos!
```

**Por qué funciona:** do-while es ideal porque siempre hay que pedir al menos un número.

### Ejemplo 2: Meta de ahorro

Ahorras 200.000 al mes con 1 % de interés mensual. ¿En cuántos meses llegas a 3.000.000?

```java
double saldo = 0;
int meses = 0;
while (saldo < 3_000_000) {
    saldo = saldo * 1.01 + 200_000;
    meses++;
}
System.out.printf("%d meses, saldo $%,.0f%n", meses, saldo);
```

Salida / resultado:

```text
15 meses, saldo $3.219.379
```

**Por qué funciona:** no sabemos cuántas vueltas habrá: el while se repite mientras no se cumpla la meta.

## Ejercicios de práctica (10)

Intenta cada uno antes de abrir la solución.

### Básico

1. Muestra los números del 1 al 10 con while.

<details><summary>Ver solución</summary>

```java
int i = 1;
while (i <= 10) { System.out.println(i); i++; }
```

</details>

2. ¿Cuántas veces se ejecuta? `int i = 10; while (i < 5) { i++; }`

<details><summary>Ver solución</summary>

Ninguna: la condición es falsa desde el inicio.

</details>

3. ¿Qué es un ciclo infinito? Da un ejemplo.

<details><summary>Ver solución</summary>

Un ciclo cuya condición nunca se vuelve falsa: `int i = 1; while (i > 0) { i++; }` (hasta desbordarse). Se evita actualizando la variable de control hacia la salida.

</details>

### Intermedio

4. Lee números hasta que el usuario escriba 0 y muestra la suma y el promedio.

<details><summary>Ver solución</summary>

```java
int n, suma = 0, cont = 0;
n = sc.nextInt();
while (n != 0) { suma += n; cont++; n = sc.nextInt(); }
if (cont > 0) System.out.println("Suma " + suma + ", promedio " + (double) suma / cont);
```

</details>

5. Pide una nota hasta que sea válida (entre 0 y 5) con do-while.

<details><summary>Ver solución</summary>

```java
double nota;
do {
    System.out.print("Nota (0-5): ");
    nota = sc.nextDouble();
} while (nota < 0 || nota > 5);
```

</details>

6. Cuenta los dígitos de un número entero positivo.

<details><summary>Ver solución</summary>

```java
int cont = 0;
do { n /= 10; cont++; } while (n > 0);
```

</details>

7. Invierte los dígitos de un número (1234 → 4321).

<details><summary>Ver solución</summary>

```java
int inv = 0;
while (n > 0) { inv = inv * 10 + n % 10; n /= 10; }
```

</details>

### Avanzado

8. Calcula el máximo común divisor de dos números con el algoritmo de Euclides.

<details><summary>Ver solución</summary>

```java
while (b != 0) { int r = a % b; a = b; b = r; }
System.out.println("MCD = " + a);
```

</details>

9. Determina si un número es primo usando while (solo hasta la raíz cuadrada).

<details><summary>Ver solución</summary>

```java
boolean primo = n > 1;
int d = 2;
while (primo && d * d <= n) { if (n % d == 0) primo = false; d++; }
```

</details>

10. Conjetura de Collatz: si n es par, n = n/2; si es impar, n = 3n + 1. Cuenta los pasos hasta llegar a 1 desde n = 27.

<details><summary>Ver solución</summary>

111 pasos.

```java
int pasos = 0;
while (n != 1) { n = n % 2 == 0 ? n / 2 : 3 * n + 1; pasos++; }
```

</details>

## Taller en clase

1. Pide un número entre 1 y 10 hasta que el usuario lo escriba bien (do-while).
2. Lee números hasta que llegue un 0 y muestra cuántos fueron positivos, cuántos negativos y la suma de cada grupo.
3. Cuenta los dígitos de un número entero con while (divide entre 10 hasta llegar a 0).
4. Adivina el número: el computador piensa un número de 1 a 100 y da pistas “mayor” o “menor”; cuenta los intentos.

## Reto de la semana

Calcula el máximo común divisor de dos números con el algoritmo de Euclides usando while.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Liang (2012), secciones 4.1 a 4.6.

## Videos y recursos

- [Ada Lovelace, la primera programadora (BBC)](https://www.bbc.co.uk/programmes/b0092j0x)
- [Buscar en YouTube: ciclo while do while java](https://www.youtube.com/results?search_query=ciclo+while+do+while+java)
- [Buscar en YouTube: ciclo while y do while java](https://www.youtube.com/results?search_query=ciclo+while+y+do+while+java)
- [Buscar en YouTube: ejercicios de ciclos java resueltos](https://www.youtube.com/results?search_query=ejercicios+de+ciclos+java+resueltos)
