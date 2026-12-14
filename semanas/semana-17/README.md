# Semana 17: Semana de exámenes finales

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Examen final integrador del curso.

**Examen final**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-17

## Objetivos

- Demostrar el dominio de todos los temas del curso.
- Revisar tu desempeño y planear cómo seguir aprendiendo.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Indicaciones del examen |
| 100 min | Examen final individual |
| 5 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 40 min | Revisión del examen y notas definitivas |
| 40 min | ¿Y ahora qué? Ruta hacia Paradigmas y Estructuras de Datos |
| 40 min | Evaluación del curso por parte de los estudiantes |

## ¿Dónde se usa esto?

- **Lo que sigue:** Lo aprendido es la base de Paradigmas de Programación (objetos) y de Estructuras de Datos. Sigue practicando en plataformas de retos como HackerRank, LeetCode o Codeforces.

## Explicación

### Qué entra

Todo el curso: tipos, operadores, métodos, condicionales, ciclos, arreglos, matrices, cadenas y recursión. El examen combina preguntas de seguimiento de código y un programa para escribir.

### Cómo prepararte

Repite los quices de todas las semanas, rehaz los retos y practica pruebas de escritorio. Duerme bien la noche anterior.

## Diagrama: Mapa completo del curso

```mermaid
mindmap
  root((Programación de Computadores))
    Algoritmos
      Análisis
      Diagramas de flujo
    Java
      Tipos y operadores
      Métodos
    Control
      Condicionales
      Ciclos
    Datos
      Arreglos
      Matrices
      Cadenas
    Recursión
      Caso base
      Divide y vencerás
      Backtracking
```

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Lee n y muestra si es par o impar, positivo o negativo.

<details><summary>Ver solución</summary>

Dos condicionales independientes.

</details>

2. Muestra la tabla de multiplicar del 1 al 10 en forma de matriz.

<details><summary>Ver solución</summary>

Dos for anidados con printf("%4d").

</details>

3. Cuenta las mayúsculas de una cadena.

<details><summary>Ver solución</summary>

`Character.isUpperCase(c)` dentro de un ciclo.

</details>

### Intermedio

4. Lee un arreglo de n enteros y muestra los que se repiten (sin repetirlos en la salida).

<details><summary>Ver solución</summary>

Ordena y compara vecinos, o usa dos ciclos con una bandera.

</details>

5. Calcula la suma de cada fila de una matriz y di cuál fila tiene la mayor suma.

<details><summary>Ver solución</summary>

Acumulador por fila y búsqueda del máximo.

</details>

6. Escribe un método recursivo que cuente los dígitos pares de un número.

<details><summary>Ver solución</summary>

`if (n == 0) return 0; return (n % 10 % 2 == 0 ? 1 : 0) + pares(n / 10);`

</details>

### Avanzado

7. Sistema de notas completo: matriz estudiantes × cortes (30/30/40), definitiva, estado y mejor estudiante, con menú.

<details><summary>Ver solución</summary>

Integra todos los temas: métodos, ciclos, condicionales, matrices y cadenas.

</details>

8. Convierte un número romano a decimal (MCMXCIV → 1994).

<details><summary>Ver solución</summary>

Recorre de izquierda a derecha: si el valor actual es menor que el siguiente, se resta; si no, se suma.

</details>

9. Búsqueda de palabras en una sopa de letras (matriz de caracteres) en horizontal y vertical.

<details><summary>Ver solución</summary>

Para cada casilla que coincide con la primera letra, intenta formar la palabra hacia la derecha y hacia abajo.

</details>

## Taller en clase

1. Resuelve de nuevo los quices de las 16 semanas y anota los temas que fallas.
2. Escribe sin ayuda: el máximo de una matriz, contar palabras de una frase y factorial recursivo.

## Evidencia de aprendizaje

Examen final (15 %). Límite de calificaciones del tercer corte y definitivas según el calendario académico.

## Videos y recursos

- [Buscar en YouTube: ejercicios java principiantes repaso final](https://www.youtube.com/results?search_query=ejercicios+java+principiantes+repaso+final)
- [Buscar en YouTube: ejercicios de programacion java para examen](https://www.youtube.com/results?search_query=ejercicios+de+programacion+java+para+examen)
