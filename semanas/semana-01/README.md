# Semana 1: Problema, algoritmo, lenguaje y programa

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Presentación del curso y conceptos básicos: de un problema real a un programa que lo resuelve.

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-1

## Objetivos

- Conocer la metodología, la evaluación y el proyecto del curso.
- Diferenciar problema, algoritmo, lenguaje de programación y programa.
- Describir un algoritmo con entradas, proceso y salidas.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 20 min | Presentación: docente, estudiantes, reglas del curso y aula virtual |
| 30 min | ¿Qué hace un programador? Del problema al programa |
| 50 min | Práctica: algoritmos cotidianos en parejas (preparar un tinto, sacar dinero de un cajero) |
| 20 min | Socialización y cierre |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 15 min | Repaso: las cuatro palabras clave del curso |
| 45 min | Primeros pasos en code.org: secuencias y repeticiones |
| 45 min | Diagramas de flujo y pseudocódigo de tres problemas |
| 15 min | Quiz de autoevaluación |

## ¿Dónde se usa esto?

- **Aplicaciones de domicilios:** Rappi o iFood ejecutan algoritmos para asignar el domiciliario más cercano: leen tu ubicación, calculan distancias, comparan y deciden. Todo empieza con un problema bien definido.
- **Cajeros automáticos:** Un cajero sigue un algoritmo estricto: validar tarjeta, pedir clave, verificar saldo, entregar dinero y registrar. Si un paso queda en otro orden, el banco pierde plata.
- **Tu día a día:** Una receta, las instrucciones para armar un mueble o la ruta que sigues para llegar a la universidad son algoritmos: pasos finitos, ordenados y sin ambigüedad.

## Material de clase

- [Presentación del curso](../../material/semana-01/presentacion-del-curso.pdf) (PDF, 5.0 MB)
- [El plano algorítmico](../../material/semana-01/el-plano-algoritmico.pdf) (PDF, 1.6 MB)
- [Retos lógicos: 5 casos de estudio](../../material/semana-01/retos-logicos.pdf) (PDF, 0.9 MB)
- [Taller sesión 1: problema, algoritmo, lenguaje y datos](../../material/semana-01/taller-sesion-1.pdf) (PDF, 0.2 MB)
- [Enunciado del proyecto: inventario BiblioPoli](../../material/semana-01/proyecto-bibliopoli.pdf) (PDF, 0.1 MB)

## Programa completo en Java: Algoritmo para el robot

Arma una secuencia de instrucciones (avanzar, girar a la derecha, girar a la izquierda) para que el robot llegue a la estrella sin chocar. El programa ejecuta tu algoritmo paso a paso y te dice en qué instrucción falló.

![Algoritmo para el robot](../../java/semana-01/RobotAlgoritmo.png)

Código: [RobotAlgoritmo.java](../../java/semana-01/RobotAlgoritmo.java)

Para ejecutarlo: `java RobotAlgoritmo.java` (Java 21 o superior), o pégalo en una clase nueva de Eclipse o NetBeans.

### Retos para ampliar

1. Termina el algoritmo de ejemplo para que el robot llegue a la meta con la menor cantidad de instrucciones.
2. Agrega la instrucción REPETIR 3 AVANZAR para escribir algoritmos más cortos.
3. Cuenta los pasos y muestra un puntaje: menos instrucciones, más puntos.
4. Agrega un segundo mapa y un botón para cambiar de nivel.

## Explicación

### Problema

Un problema es una situación con **datos de entrada** y un **resultado esperado**. Antes de programar hay que entenderlo: ¿qué me dan?, ¿qué me piden?, ¿qué condiciones debe cumplir la respuesta?

### Algoritmo

Secuencia **finita**, **ordenada** y **sin ambigüedades** de pasos que resuelve un problema. Una receta de cocina es un algoritmo si cada paso es preciso: “agregue sal al gusto” no lo es para un computador.

### Lenguaje y programa

Un lenguaje de programación (Java, Python, C) tiene reglas de escritura (sintaxis) y de significado (semántica). Un **programa** es un algoritmo escrito en un lenguaje que el computador puede ejecutar.

### Entrada, proceso, salida

Todo programa de este curso sigue el modelo E-P-S: leer datos, transformarlos y mostrar resultados. Identificar E-P-S es el primer paso de cualquier ejercicio.

## Diagrama: Algoritmo para retirar dinero de un cajero

Diagrama de flujo: los rombos son decisiones, los paralelogramos entradas y salidas, los rectángulos procesos.

```mermaid
flowchart TD
  A([Inicio]) --> B[/"Leer clave"/]
  B --> C{"¿Clave correcta?"}
  C -- No --> D["Intentos = intentos + 1"]
  D --> E{"¿Intentos = 3?"}
  E -- Sí --> F[/"Bloquear tarjeta"/] --> Z([Fin])
  E -- No --> B
  C -- Sí --> G[/"Leer valor a retirar"/]
  G --> H{"¿Valor ≤ saldo?"}
  H -- No --> I[/"Fondos insuficientes"/] --> Z
  H -- Sí --> J["saldo = saldo - valor"]
  J --> K[/"Entregar dinero e imprimir recibo"/] --> Z
```

## Diagrama: Del problema al programa

Las fases de la solución de problemas con computador.

```mermaid
flowchart LR
  P["Problema"] --> A["Análisis: entradas, salidas, restricciones"]
  A --> D["Diseño: algoritmo en pseudocódigo o diagrama"]
  D --> C["Codificación en Java"]
  C --> T["Prueba con casos"]
  T -- "error" --> D
  T -- "funciona" --> M["Programa terminado"]
```

## Tu primer programa en Java

No te preocupes aún por cada palabra: en las próximas semanas entenderás todas.

```java
public class Saludo {
    public static void main(String[] args) {
        // Salida: mostrar un mensaje en la consola
        System.out.println("¡Hola! Bienvenido a Programación de Computadores");
        System.out.println("Problema → Algoritmo → Programa");
    }
}
```

## Ejemplos resueltos

### Ejemplo 1: Promedio de tres notas

Problema: leer tres notas y mostrar el promedio. **Entradas:** n1, n2, n3 (reales entre 0 y 5). **Proceso:** promedio = (n1 + n2 + n3) / 3. **Salida:** el promedio. Primero en pseudocódigo y luego en Java.

```java
// Pseudocódigo
// Inicio
//   Leer n1, n2, n3
//   promedio <- (n1 + n2 + n3) / 3
//   Escribir promedio
// Fin
import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nota 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = sc.nextDouble();
        System.out.print("Nota 3: ");
        double n3 = sc.nextDouble();
        double promedio = (n1 + n2 + n3) / 3;
        System.out.println("Promedio: " + promedio);
    }
}
```

Salida / resultado:

```text
Nota 1: 3.5
Nota 2: 4.0
Nota 3: 4.5
Promedio: 4.0
```

**Por qué funciona:** cada paso del pseudocódigo se convierte en una instrucción de Java: Leer → Scanner, asignar → =, Escribir → println.

### Ejemplo 2: ¿Es un algoritmo o no?

Analiza la instrucción “Lavar el carro hasta que quede limpio”. ¿Es finita? ¿Es precisa? Reescríbela como algoritmo.

**Por qué funciona:** “Limpio” es ambiguo y podría no terminar. Un algoritmo lo hace preciso: 1. Mojar el carro. 2. Aplicar jabón por secciones (techo, capó, puertas, baúl). 3. Enjuagar cada sección. 4. Secar. Cada paso es claro y el número de pasos es finito.

## Ejercicios de práctica (9)

Intenta cada uno antes de abrir la solución.

### Básico

1. Escribe un algoritmo (en pasos numerados) para preparar arepa con queso.

<details><summary>Ver solución</summary>

Ejemplo: 1. Sacar la arepa y el queso. 2. Calentar la plancha. 3. Poner la arepa 3 minutos por lado. 4. Abrir la arepa. 5. Poner el queso. 6. Calentar 1 minuto. 7. Servir. Debe ser finito, ordenado y preciso.

</details>

2. Identifica entradas, proceso y salida para: calcular el área de un círculo.

<details><summary>Ver solución</summary>

Entrada: radio. Proceso: área = π × radio². Salida: área.

</details>

3. Identifica entradas, proceso y salida para: convertir dólares a pesos.

<details><summary>Ver solución</summary>

Entradas: cantidad en dólares y valor del dólar (tasa). Proceso: pesos = dólares × tasa. Salida: pesos.

</details>

4. ¿Cuáles son las tres características de un algoritmo?

<details><summary>Ver solución</summary>

Finito (termina), preciso o definido (cada paso es claro y da el mismo resultado con los mismos datos) y ordenado (tiene una secuencia).

</details>

### Intermedio

5. Escribe en pseudocódigo un algoritmo que lea el precio de un producto y la cantidad comprada, y muestre el total con IVA del 19 %.

<details><summary>Ver solución</summary>

```text
Inicio
  Leer precio, cantidad
  subtotal <- precio * cantidad
  iva <- subtotal * 0.19
  total <- subtotal + iva
  Escribir "Total a pagar: ", total
Fin
```

</details>

6. Dibuja el diagrama de flujo de un algoritmo que lea la edad de una persona y diga si es mayor de edad.

<details><summary>Ver solución</summary>

Inicio → Leer edad → ¿edad ≥ 18? → Sí: Escribir “Mayor de edad” / No: Escribir “Menor de edad” → Fin.

</details>

7. Haz la prueba de escritorio del algoritmo del IVA con precio = 10.000 y cantidad = 3.

<details><summary>Ver solución</summary>

subtotal = 30.000; iva = 5.700; total = 35.700.

</details>

### Avanzado

8. Escribe un algoritmo que lea la hora en formato de 24 horas (0 a 23) y la muestre en formato de 12 horas con a. m. o p. m.

<details><summary>Ver solución</summary>

```text
Inicio
  Leer h
  Si h = 0 entonces Escribir "12 a. m."
  Sino si h < 12 entonces Escribir h, " a. m."
  Sino si h = 12 entonces Escribir "12 p. m."
  Sino Escribir h - 12, " p. m."
Fin
```

</details>

9. Un parqueadero cobra 3.000 pesos la primera hora y 2.000 cada hora adicional (fracción cuenta como hora completa). Escribe el análisis y el pseudocódigo.

<details><summary>Ver solución</summary>

Entradas: minutos estacionado. Horas = techo(minutos / 60). Si horas ≤ 1, cobro = 3.000; si no, cobro = 3.000 + (horas − 1) × 2.000.

```text
Inicio
  Leer minutos
  horas <- techo(minutos / 60)
  Si horas <= 1 entonces cobro <- 3000
  Sino cobro <- 3000 + (horas - 1) * 2000
  Escribir cobro
Fin
```

</details>

## Taller en clase

1. Escribe el algoritmo para sacar 200.000 pesos de un cajero. Marca qué pasos son entradas, procesos y salidas.
2. Escribe en pseudocódigo un algoritmo que reciba dos números y muestre el mayor.
3. Dibuja el diagrama de flujo del ejercicio anterior con los símbolos de inicio, entrada, decisión, salida y fin.
4. Completa los niveles 1 a 5 de un curso introductorio en code.org/learn y toma captura del avance.

## Reto de la semana

Escribe un algoritmo para calcular cuánto pagas en un taxi en Bogotá dado el número de unidades marcadas, el valor por unidad y el recargo nocturno. ¿Qué datos necesitas?

## Evidencia de aprendizaje

Algoritmos del taller (pseudocódigo y diagrama) subidos al aula virtual.

## Trabajo autónomo

Instala Java (JDK 21) y Eclipse o NetBeans en tu computador siguiendo la guía de la semana 3. Si tienes problemas, tráelos a clase.

## Videos y recursos

- [Introducción a la programación (video del parcelador)](https://www.youtube.com/watch?v=03ogf95osXw)
- [¿Qué es un algoritmo? (video del parcelador)](https://www.youtube.com/watch?v=6hfOvs8pY1k)
- [Ejercicios introductorios: code.org/learn](https://code.org/learn)
- [Buscar en YouTube: que es un algoritmo para principiantes](https://www.youtube.com/results?search_query=que+es+un+algoritmo+para+principiantes)
- [Buscar en YouTube: diagramas de flujo ejemplos resueltos](https://www.youtube.com/results?search_query=diagramas+de+flujo+ejemplos+resueltos)
- [Buscar en YouTube: pseudocodigo ejemplos basicos](https://www.youtube.com/results?search_query=pseudocodigo+ejemplos+basicos)
