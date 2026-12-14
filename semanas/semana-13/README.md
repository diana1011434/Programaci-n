# Semana 13: Cadenas de caracteres

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Recorrer, buscar, cortar y transformar texto con la clase String.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-13

## Objetivos

- Recorrer una cadena carácter por carácter.
- Usar substring, indexOf, replace, split, trim y StringBuilder.
- Resolver problemas de procesamiento de texto.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Reto relámpago: ¿cuántas vocales tiene tu nombre completo? |
| 40 min | Métodos de String y la clase Character |
| 50 min | Laboratorio de String |
| 15 min | Cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 10 min | Repaso |
| 30 min | StringBuilder y concatenación eficiente |
| 65 min | Taller de procesamiento de texto |
| 15 min | Quiz |

## ¿Dónde se usa esto?

- **Validación de formularios:** Comprobar que un correo tenga @ y un punto, o que una contraseña tenga mayúsculas y números, es procesamiento de cadenas.
- **Buscadores:** Google y los buscadores de las tiendas comparan, recortan y normalizan textos para encontrar coincidencias.
- **Ciberseguridad:** El cifrado César y otros cifrados clásicos desplazan caracteres de una cadena.

## Material de clase

- [Cadenas de texto: la clase String](../../material/semana-13/cadenas-string.pdf) (PDF, 0.3 MB)

## Programa completo en Java: El ahorcado

Adivina la palabra letra por letra antes de completar el dibujo. La palabra secreta es un String y el avance se arma con un StringBuilder; el programa usa charAt, indexOf, contains, length y repeat.

![El ahorcado](../../java/semana-13/Ahorcado.png)

Código: [Ahorcado.java](../../java/semana-13/Ahorcado.java)

Para ejecutarlo: `java Ahorcado.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Agrega categorías de palabras (lenguajes, estructuras, comandos) y muestra la categoría como pista.
2. Permite escribir la palabra completa para arriesgar.
3. Lee las palabras desde un String separado por comas usando split.
4. Acepta letras con tilde y la Ñ.

## Explicación

### Recorrer

`for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); }`. La clase `Character` ayuda: `isLetter`, `isDigit`, `toUpperCase`.

### Buscar y cortar

`indexOf("x")` da la primera posición o -1. `substring(a, b)` toma desde a hasta b − 1. `split(",")` parte la cadena en un arreglo.

### Transformar

`trim()` quita espacios de los extremos; `replace` reemplaza; `toLowerCase` y `toUpperCase` cambian mayúsculas.

### StringBuilder

Concatenar con `+` dentro de un ciclo crea muchas cadenas. `StringBuilder` es mutable y eficiente: `sb.append(x)`, `sb.reverse()`, `sb.toString()`.

## Diagrama: Una cadena es una secuencia de caracteres

s.charAt(5) es M; s.length() es 10. Las cadenas en Java son inmutables.

```mermaid
flowchart LR
  subgraph S["String s = HOLA MUNDO"]
    direction LR
    c0["H<br>0"] --- c1["O<br>1"] --- c2["L<br>2"] --- c3["A<br>3"] --- c4["espacio<br>4"] --- c5["M<br>5"] --- c6["U<br>6"] --- c7["N<br>7"] --- c8["D<br>8"] --- c9["O<br>9"]
  end
```

## Código de ejemplo

```java
public class Texto {
    static boolean esPalindromo(String s) {
        String t = s.toLowerCase().replace(" ", "");
        return t.equals(new StringBuilder(t).reverse().toString());
    }
    static String iniciales(String nombre) {
        StringBuilder sb = new StringBuilder();
        for (String p : nombre.trim().split(" +")) sb.append(Character.toUpperCase(p.charAt(0)));
        return sb.toString();
    }
    public static void main(String[] args) {
        String correo = "diana.arias@correo.edu.co";
        int arroba = correo.indexOf('@');
        System.out.println("Usuario: " + correo.substring(0, arroba));
        System.out.println("Dominio: " + correo.substring(arroba + 1));
        System.out.println(iniciales("diana carolina arias sosa"));
        System.out.println(esPalindromo("Anita lava la tina"));
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: ¿Es palíndromo?

Una frase es palíndromo si se lee igual al derecho y al revés, ignorando espacios y mayúsculas: “Anita lava la tina”.

```java
static boolean palindromo(String s) {
    String t = s.toLowerCase().replace(" ", "");
    int i = 0, j = t.length() - 1;
    while (i < j) {
        if (t.charAt(i) != t.charAt(j)) return false;
        i++; j--;
    }
    return true;
}
```

Salida / resultado:

```text
palindromo("Anita lava la tina") -> true
```

**Por qué funciona:** dos índices avanzan desde los extremos hacia el centro comparando caracteres.

### Ejemplo 2: Validar una contraseña

Al menos 8 caracteres, una mayúscula, una minúscula y un dígito.

```java
static boolean segura(String p) {
    if (p.length() < 8) return false;
    boolean may = false, min = false, dig = false;
    for (char c : p.toCharArray()) {
        if (Character.isUpperCase(c)) may = true;
        else if (Character.isLowerCase(c)) min = true;
        else if (Character.isDigit(c)) dig = true;
    }
    return may && min && dig;
}
```

Salida / resultado:

```text
segura("Poli2027") -> true
segura("poli2027") -> false
```

**Por qué funciona:** banderas booleanas que se encienden al encontrar cada tipo de carácter.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Cuenta las vocales de una frase.

<details><summary>Ver solución</summary>

`if ("aeiouáéíóú".indexOf(Character.toLowerCase(c)) >= 0) n++;`

</details>

2. Invierte una cadena con un ciclo.

<details><summary>Ver solución</summary>

Recorre de length() − 1 a 0 y concatena, o usa `new StringBuilder(s).reverse()`.

</details>

3. ¿Por qué se compara con `equals` y no con `==`?

<details><summary>Ver solución</summary>

== compara referencias (si es el mismo objeto); equals compara el contenido.

</details>

### Intermedio

4. Cuenta las palabras de una frase.

<details><summary>Ver solución</summary>

`s.trim().split("\\s+").length` (si la frase no está vacía).

</details>

5. Pon en mayúscula la primera letra de cada palabra: “juan pérez” → “Juan Pérez”.

<details><summary>Ver solución</summary>

Divide con split, y en cada palabra concatena `toUpperCase()` del primer carácter con el resto.

</details>

6. Valida un correo: una sola @, texto antes, y un punto después de la @.

<details><summary>Ver solución</summary>

`int a = s.indexOf('@'); return a > 0 && a == s.lastIndexOf('@') && s.indexOf('.', a) > a + 1;`

</details>

### Avanzado

7. Cifrado César: desplaza cada letra k posiciones en el alfabeto (con vuelta de Z a A).

<details><summary>Ver solución</summary>

```java
StringBuilder r = new StringBuilder();
for (char c : s.toUpperCase().toCharArray())
    r.append(Character.isLetter(c) ? (char) ('A' + (c - 'A' + k) % 26) : c);
```

</details>

8. Determina si dos palabras son anagramas (“roma” y “amor”).

<details><summary>Ver solución</summary>

Ordena los caracteres de ambas (toCharArray + Arrays.sort) y compara, o cuenta frecuencias con un arreglo de 26.

</details>

9. Comprime una cadena contando repeticiones: “aaabccdddd” → “a3b1c2d4”.

<details><summary>Ver solución</summary>

Recorre llevando el carácter actual y un contador; cuando cambia, agrega carácter y conteo al StringBuilder.

</details>

## Taller en clase

1. Cuenta vocales, consonantes, dígitos y espacios de una frase.
2. Valida un correo: tiene una sola @, algo antes y un punto después de la @.
3. Lee una fecha “dd/mm/aaaa” con split y muestra el mes en letras.
4. Cifrado César: desplaza cada letra k posiciones y luego descifra.

## Reto de la semana

Programa que reciba un párrafo y muestre la palabra más larga y cuántas veces aparece cada palabra.

## Evidencia de aprendizaje

Quiz, actividad de práctica o taller evaluativo propuesto por la docente.

## Lectura

Downey (2020), capítulo 8 (Think Java, versión libre en línea).

## Videos y recursos

- [Think Java (libro libre)](https://greenteapress.com/wp/think-java-2e/)
- [Clase String (documentación)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
- [Buscar en YouTube: cadenas String java ejercicios](https://www.youtube.com/results?search_query=cadenas+String+java+ejercicios)
- [Buscar en YouTube: palindromo java](https://www.youtube.com/results?search_query=palindromo+java)
