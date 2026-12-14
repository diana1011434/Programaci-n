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

## Explicación

### Recorrer

`for (int i = 0; i < s.length(); i++) { char c = s.charAt(i); }`. La clase `Character` ayuda: `isLetter`, `isDigit`, `toUpperCase`.

### Buscar y cortar

`indexOf("x")` da la primera posición o -1. `substring(a, b)` toma desde a hasta b − 1. `split(",")` parte la cadena en un arreglo.

### Transformar

`trim()` quita espacios de los extremos; `replace` reemplaza; `toLowerCase` y `toUpperCase` cambian mayúsculas.

### StringBuilder

Concatenar con `+` dentro de un ciclo crea muchas cadenas. `StringBuilder` es mutable y eficiente: `sb.append(x)`, `sb.reverse()`, `sb.toString()`.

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
