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

## Explicación

### while

Evalúa la condición **antes** de cada vuelta. Si es falsa desde el principio, el cuerpo no se ejecuta nunca. Algo dentro del ciclo debe hacer que la condición se vuelva falsa; si no, ciclo infinito.

### do-while

Ejecuta el cuerpo **al menos una vez** y luego evalúa. Ideal para menús y para pedir un dato hasta que sea válido.

### Contador y acumulador

Contador: `c++` (cuenta cuántas veces pasa algo). Acumulador: `suma += x` (va sumando valores). Ambos se inicializan antes del ciclo.

### Centinela

Un valor especial que indica “terminé”, por ejemplo -1 al ingresar notas. El centinela no se procesa como dato.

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
