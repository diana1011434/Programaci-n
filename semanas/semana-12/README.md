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

## Explicación

### Transpuesta

La transpuesta de una matriz de f×c es una de c×f donde `t[j][i] = m[i][j]`.

### Matrices en métodos

`static int[][] transponer(int[][] m)` crea y retorna una matriz nueva. Igual que con arreglos, si modificas `m` dentro del método cambias la original.

### String

Una cadena es una secuencia de caracteres. Es **inmutable**: los métodos no la cambian, retornan una nueva. `s.length()`, `s.charAt(i)`, `s.toUpperCase()`.

### Comparar cadenas

`==` compara referencias, no contenido. Usa `s.equals(t)` o `s.equalsIgnoreCase(t)`.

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

## Código en este repositorio

- [ArreglosMatricesCASOS](../../ArreglosMatricesCASOS)
