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

## Explicación

### Problema

Un problema es una situación con **datos de entrada** y un **resultado esperado**. Antes de programar hay que entenderlo: ¿qué me dan?, ¿qué me piden?, ¿qué condiciones debe cumplir la respuesta?

### Algoritmo

Secuencia **finita**, **ordenada** y **sin ambigüedades** de pasos que resuelve un problema. Una receta de cocina es un algoritmo si cada paso es preciso: “agregue sal al gusto” no lo es para un computador.

### Lenguaje y programa

Un lenguaje de programación (Java, Python, C) tiene reglas de escritura (sintaxis) y de significado (semántica). Un **programa** es un algoritmo escrito en un lenguaje que el computador puede ejecutar.

### Entrada, proceso, salida

Todo programa de este curso sigue el modelo E-P-S: leer datos, transformarlos y mostrar resultados. Identificar E-P-S es el primer paso de cualquier ejercicio.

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
