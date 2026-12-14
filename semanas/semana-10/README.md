# Semana 10: Semana de receso: repaso autónomo

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Semana sin clase presencial según el calendario académico. Ponte al día y adelanta el proyecto.

**Receso**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-10

## Objetivos

- Repasar condicionales, ciclos y arreglos a tu ritmo.
- Adelantar la entrega 2 del proyecto.
- Llegar al segundo corte sin temas pendientes.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| Libre | Repasa los quices de las semanas 5 a 9 y vuelve a hacer los que fallaste |
| Libre | Resuelve tres ejercicios del taller que no terminaste |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| Libre | Reunión de equipo del proyecto: lista de tareas de la entrega 2 |
| Libre | Lectura complementaria: recursos de la semana 9 |

## ¿Dónde se usa esto?

- **Repasar como en el trabajo:** En una empresa de software nadie programa “de memoria”: se reutilizan soluciones probadas. Repasar los patrones (contador, acumulador, bandera, búsqueda) te hace más rápido.
- **Prepararte para el parcial 2:** Los problemas del segundo corte combinan condicionales, ciclos y arreglos. Esta semana es para integrar.

## Material de clase

- [Laboratorio de repaso: 30 casos para resolver](../../material/semana-10/laboratorio-30-casos.pdf) (PDF, 0.1 MB)

## Explicación

### Cómo estudiar programación

Programar se aprende programando: lee el ejercicio, escribe la especificación, haz la prueba de escritorio y solo después codifica. Si te bloqueas más de 20 minutos, cambia de ejercicio y vuelve después.

### Autoevaluación

Puedes explicar sin mirar: la diferencia entre while y do-while; por qué el máximo se inicializa con el primer elemento; qué pasa al acceder a una posición fuera del arreglo. Si no, repasa esas semanas.

## Diagrama: Mapa del curso hasta ahora

Todo lo que llevas del semestre en un solo mapa.

```mermaid
mindmap
  root((Programación))
    Algoritmos
      Entradas y salidas
      Diagramas de flujo
      Pseudocódigo
    Java básico
      Tipos de datos
      Operadores
      Métodos
    Control
      if else
      switch
      while do-while
      for
    Arreglos
      Recorrer
      Buscar
      Contar
```

## Ejemplos resueltos

### Ejemplo 1: Problema integrador: notas de un grupo

Lee n notas, valida que estén entre 0 y 5, y muestra promedio, nota máxima, cuántos aprobaron y el estado del grupo.

```java
import java.util.Scanner;

public class ReporteGrupo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double[] notas = new double[n];
        for (int i = 0; i < n; i++) {
            do { notas[i] = sc.nextDouble(); } while (notas[i] < 0 || notas[i] > 5);
        }
        double suma = 0, max = notas[0];
        int aprobados = 0;
        for (double x : notas) {
            suma += x;
            if (x > max) max = x;
            if (x >= 3) aprobados++;
        }
        double prom = suma / n;
        String estado = prom >= 4 ? "Excelente" : prom >= 3 ? "Bueno" : "En riesgo";
        System.out.printf("Promedio %.2f | Máx %.1f | Aprobados %d de %d | %s%n", prom, max, aprobados, n, estado);
    }
}
```

Salida / resultado:

```text
Promedio 3,72 | Máx 4,8 | Aprobados 4 de 5 | Bueno
```

**Por qué funciona:** combina un do-while para validar, un for para leer, un acumulador, un contador y la búsqueda del máximo.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Muestra los múltiplos de 3 entre 1 y 100 y cuántos son.

<details><summary>Ver solución</summary>

33 múltiplos. Usa un for de 3 en 3 o un if con % 3 == 0 y un contador.

</details>

2. Lee 10 números y di cuál es el menor.

<details><summary>Ver solución</summary>

Guarda el primero como menor y compara los siguientes.

</details>

3. Escribe un método `static boolean aprobo(double nota)`.

<details><summary>Ver solución</summary>

`return nota >= 3.0;`

</details>

### Intermedio

4. Calcula la suma de los dígitos de un número de cualquier tamaño con while.

<details><summary>Ver solución</summary>

`while (n > 0) { s += n % 10; n /= 10; }`

</details>

5. Lee un arreglo y muestra cuántos elementos son mayores que el promedio.

<details><summary>Ver solución</summary>

Dos recorridos: primero el promedio, luego el conteo (ver semana 8).

</details>

6. Menú con do-while y switch: 1 área del círculo, 2 área del rectángulo, 3 salir.

<details><summary>Ver solución</summary>

Repite el menú mientras la opción sea distinta de 3; cada case llama a un método.

</details>

### Avanzado

7. Muestra los primeros 20 números primos usando un método `esPrimo`.

<details><summary>Ver solución</summary>

```java
int c = 0, n = 2;
while (c < 20) { if (esPrimo(n)) { System.out.print(n + " "); c++; } n++; }
```

</details>

8. Simula 1.000 lanzamientos de dos dados y muestra la frecuencia de cada suma (2 a 12). ¿Cuál sale más?

<details><summary>Ver solución</summary>

El 7, porque tiene más combinaciones (6 de 36). Usa un arreglo contador de 13 posiciones.

</details>

9. Lee una cadena de calificaciones separadas por comas (“4.5,3.2,2.8”) y calcula el promedio.

<details><summary>Ver solución</summary>

`String[] p = s.split(","); for (String x : p) suma += Double.parseDouble(x.trim());`

</details>

## Taller en clase

1. Haz de nuevo, sin mirar la solución, el ejercicio del parqueadero (semana 5) y el de las notas con centinela (semana 7).
2. Programa que lea 10 números en un arreglo y muestre: suma, promedio, mayor, menor y cuántos están por encima del promedio.
3. Revisa el código de tu proyecto: nombres de variables, indentación y comentarios.

## Evidencia de aprendizaje

No hay evaluación esta semana.

## Trabajo autónomo

Dedica al menos 4 horas: 2 a repasar y 2 al proyecto.

## Videos y recursos

- [Buscar en YouTube: ejercicios resueltos java ciclos y arreglos](https://www.youtube.com/results?search_query=ejercicios+resueltos+java+ciclos+y+arreglos)
- [Practica en línea: Exercism, ruta de Java](https://exercism.org/tracks/java)
- [Buscar en YouTube: ejercicios integradores java arreglos ciclos](https://www.youtube.com/results?search_query=ejercicios+integradores+java+arreglos+ciclos)
