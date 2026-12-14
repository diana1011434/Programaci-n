# Semana 12: Operaciones con matrices e introducción a las cadenas

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Transpuesta, búsqueda en matrices y primeros pasos con String.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-12

## Objetivos

- Implementar transpuesta y búsqueda en matrices.
- Escribir métodos que reciban y retornen matrices.
- Conocer la clase String y sus métodos básicos.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Socialización del parcial 2 |
| 35 min | Métodos con matrices; transpuesta y búsqueda |
| 50 min | Taller: juego de triqui |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Video: Alan Turing |
| 35 min | String: inmutabilidad, length, charAt, equals |
| 60 min | Laboratorio de cadenas |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Gráficos y videojuegos:** Rotar, escalar o mover una figura en pantalla se hace multiplicando matrices.
- **Inteligencia artificial:** Las redes neuronales multiplican millones de matrices por segundo; es la operación más importante de la IA.
- **Mensajes y textos:** Las cadenas aparecen en todo: validar correos, contar palabras, generar usuarios.

## Material de clase

- [Taller: arreglos, matrices, cadenas y ciclos](../../material/semana-12/taller-arreglos-matrices-cadenas.pdf) (PDF, 0.1 MB)

## Programa completo en Java: El juego de la vida

Una matriz de células vivas y muertas que evoluciona sola: en cada generación se recorre la matriz, se cuentan los 8 vecinos de cada celda y se llena una matriz nueva con las reglas de Conway. Haz clic para dar vida a una célula.

![El juego de la vida](../../java/semana-12/JuegoDeLaVida.png)

Código: [JuegoDeLaVida.java](../../java/semana-12/JuegoDeLaVida.java)

Para ejecutarlo: `java JuegoDeLaVida.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Explica por qué se necesita una matriz nueva y no se puede modificar la misma mientras se recorre.
2. Agrega un contador de células que nacen y mueren en cada generación.
3. Cambia las reglas (por ejemplo, nace con 3 o 6 vecinos) y describe qué pasa.
4. Agrega botones para dibujar figuras conocidas: bloque, parpadeador y nave.

## Explicación

### Transpuesta

La transpuesta de una matriz de f×c es una de c×f donde `t[j][i] = m[i][j]`.

### Matrices en métodos

`static int[][] transponer(int[][] m)` crea y retorna una matriz nueva. Igual que con arreglos, si modificas `m` dentro del método cambias la original.

### String

Una cadena es una secuencia de caracteres. Es **inmutable**: los métodos no la cambian, retornan una nueva. `s.length()`, `s.charAt(i)`, `s.toUpperCase()`.

### Comparar cadenas

`==` compara referencias, no contenido. Usa `s.equals(t)` o `s.equalsIgnoreCase(t)`.

## Diagrama: Multiplicación de matrices

Las columnas de A deben ser iguales a las filas de B.

```mermaid
flowchart LR
  A["A: 2 × 3"] --> X(("×"))
  B["B: 3 × 2"] --> X
  X --> C["C: 2 × 2"]
  N["C[i][j] = suma de A[i][k] · B[k][j]<br>para k = 0 .. 2"] -.-> C
```

## Triqui: ¿alguien ganó?

```java
public class Triqui {
    static boolean gana(char[][] t, char j) {
        for (int i = 0; i < 3; i++) {
            if (t[i][0] == j && t[i][1] == j && t[i][2] == j) return true;  // fila
            if (t[0][i] == j && t[1][i] == j && t[2][i] == j) return true;  // columna
        }
        if (t[0][0] == j && t[1][1] == j && t[2][2] == j) return true;      // diagonal
        return t[0][2] == j && t[1][1] == j && t[2][0] == j;                // secundaria
    }
    public static void main(String[] args) {
        char[][] t = {{'X', 'O', 'X'}, {'O', 'X', 'O'}, {'O', 'X', 'X'}};
        System.out.println("¿Ganó X? " + gana(t, 'X'));
        String jugador = "Ana";
        System.out.println(jugador.equals("ana") + " " + jugador.equalsIgnoreCase("ana"));
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Transpuesta y multiplicación

Calcula la transpuesta de A y el producto A × B.

```java
static int[][] transpuesta(int[][] a) {
    int[][] t = new int[a[0].length][a.length];
    for (int i = 0; i < a.length; i++)
        for (int j = 0; j < a[0].length; j++) t[j][i] = a[i][j];
    return t;
}
static int[][] multiplicar(int[][] a, int[][] b) {
    int[][] c = new int[a.length][b[0].length];
    for (int i = 0; i < a.length; i++)
        for (int j = 0; j < b[0].length; j++)
            for (int k = 0; k < b.length; k++) c[i][j] += a[i][k] * b[k][j];
    return c;
}
```

Salida / resultado:

```text
A = [[1,2,3],[4,5,6]]  B = [[7,8],[9,10],[11,12]]
A × B = [[58, 64], [139, 154]]
```

**Por qué funciona:** tres ciclos anidados: fila de A, columna de B y el índice k que recorre ambos.

### Ejemplo 2: Primeros métodos de String

Explora una cadena con los métodos más usados.

```java
String s = "Programación de Computadores";
System.out.println(s.length());          // 28
System.out.println(s.toUpperCase());
System.out.println(s.charAt(0));         // P
System.out.println(s.indexOf("de"));     // 13
System.out.println(s.substring(0, 11));  // Programació
System.out.println(s.contains("Compu")); // true
```

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Suma dos matrices del mismo tamaño.

<details><summary>Ver solución</summary>

`c[i][j] = a[i][j] + b[i][j];`

</details>

2. Multiplica una matriz por un escalar k.

<details><summary>Ver solución</summary>

`m[i][j] *= k;`

</details>

3. Cuenta cuántas veces aparece la letra a en una cadena.

<details><summary>Ver solución</summary>

`for (char c : s.toCharArray()) if (c == 'a') n++;`

</details>

### Intermedio

4. Verifica si una matriz es la identidad.

<details><summary>Ver solución</summary>

1 en la diagonal (i == j) y 0 fuera de ella.

</details>

5. Genera el usuario de correo: primera letra del nombre + apellido, en minúsculas (Laura Gómez → lgomez).

<details><summary>Ver solución</summary>

Usa charAt(0), toLowerCase() y reemplaza tildes con `java.text.Normalizer` o un replace por cada vocal.

</details>

6. Calcula la matriz de ventas por vendedor (filas) y mes (columnas) y muestra el total de cada vendedor y de cada mes.

<details><summary>Ver solución</summary>

Igual que el ejemplo de la semana 11: totales por fila y por columna.

</details>

### Avanzado

7. Rota una matriz cuadrada 90° a la derecha.

<details><summary>Ver solución</summary>

`r[j][n - 1 - i] = m[i][j];`

</details>

8. Calcula el determinante de una matriz 3 × 3 con la regla de Sarrus.

<details><summary>Ver solución</summary>

a(ei − fh) − b(di − fg) + c(dh − eg).

</details>

9. Juego de la vida de Conway: calcula la siguiente generación de una matriz de 0 y 1.

<details><summary>Ver solución</summary>

Cada celda cuenta sus 8 vecinas vivas: sobrevive con 2 o 3; nace con exactamente 3. Usa una matriz nueva para no mezclar generaciones.

</details>

## Taller en clase

1. Método `int[][] transponer(int[][] m)` y prueba con una matriz de 2×3.
2. Método que busque un valor en una matriz y muestre su fila y columna (o “no está”).
3. Completa el juego de triqui para dos jugadores en consola, validando posiciones ocupadas.
4. Programa que lea un nombre y muestre cuántas letras tiene, la primera y la última.

## Reto de la semana

Dada una matriz de 5×5 con alturas de un terreno, encuentra los “picos”: celdas mayores que todos sus vecinos.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo. Supletorios del parcial 2 para quienes tengan permiso.

## Lectura

Liang (2012), secciones 7.1 a 7.4.

## Videos y recursos

- [Buscar en YouTube: Crash Course Computer Science Alan Turing](https://www.youtube.com/results?search_query=Crash+Course+Computer+Science+Alan+Turing)
- [Buscar en YouTube: clase String java metodos](https://www.youtube.com/results?search_query=clase+String+java+metodos)
- [Buscar en YouTube: multiplicacion de matrices java](https://www.youtube.com/results?search_query=multiplicacion+de+matrices+java)
- [Buscar en YouTube: metodos de String java](https://www.youtube.com/results?search_query=metodos+de+String+java)

## Código en este repositorio

- [ArreglosMatricesCASOS](../../ArreglosMatricesCASOS)
