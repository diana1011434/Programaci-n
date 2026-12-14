# Semana 16: Recursión avanzada y cierre del proyecto

**Programación de Computadores** · TIC42791 · Ing. Diana Carolina Arias Sosa

> Torres de Hanói, búsqueda binaria recursiva y entrega final del proyecto.

**Entrega 3 del proyecto**

Versión interactiva (laboratorio y quiz): https://diana1011434.github.io/Programaci-n/#semana-16

## Objetivos

- Resolver problemas clásicos con recursión: Hanói y búsqueda binaria.
- Integrar todos los temas del curso en el proyecto final.
- Sustentar el proyecto explicando el código.

## Agenda presencial

### Sesión 1

| Tiempo | Actividad |
|---|---|
| 15 min | Las Torres de Hanói con discos reales o virtuales |
| 35 min | Hanói y búsqueda binaria recursiva |
| 55 min | Laboratorio y ajustes finales del proyecto |
| 15 min | Indicaciones de la sustentación |

### Sesión 2

| Tiempo | Actividad |
|---|---|
| 100 min | Sustentación de la entrega 3 del proyecto por equipos |
| 20 min | Retroalimentación y supletorios |

## Explicación

### Torres de Hanói

Para mover n discos de A a C: mover n − 1 de A a B, mover el grande de A a C, mover n − 1 de B a C. Se necesitan 2ⁿ − 1 movimientos.

### Búsqueda binaria recursiva

En un arreglo ordenado, compara con el del medio: si es menor busca en la mitad izquierda, si es mayor en la derecha. Cada llamada descarta la mitad: muy pocas comparaciones.

### Preparar la sustentación

Cada integrante debe poder explicar cualquier parte del código y hacer un cambio pequeño en vivo. Lleva casos de prueba preparados.

## Código de ejemplo

```java
public class Clasicos {
    static void hanoi(int n, char origen, char destino, char aux) {
        if (n == 0) return;
        hanoi(n - 1, origen, aux, destino);
        System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
        hanoi(n - 1, aux, destino, origen);
    }
    static int binaria(int[] a, int x, int ini, int fin) {
        if (ini > fin) return -1;                 // no está
        int mid = (ini + fin) / 2;
        if (a[mid] == x) return mid;
        if (x < a[mid]) return binaria(a, x, ini, mid - 1);
        return binaria(a, x, mid + 1, fin);
    }
    public static void main(String[] args) {
        hanoi(3, 'A', 'C', 'B');
        int[] a = {3, 8, 15, 21, 34, 50, 77, 90};
        System.out.println(binaria(a, 34, 0, a.length - 1));   // 4
    }
}
```

## Taller en clase

1. Ejecuta hanoi con 3 y 4 discos y verifica que el número de movimientos es 2ⁿ − 1.
2. Cuenta cuántas llamadas hace la búsqueda binaria en un arreglo de 1.000 elementos en el peor caso.
3. Revisa tu proyecto con la rúbrica y corrige lo que falte.

## Reto de la semana

Dibuja en consola un fractal sencillo (por ejemplo, una regla con marcas recursivas).

## Evidencia de aprendizaje

Tercera entrega del proyecto de auto-estudio con sustentación. Supletorios para quienes tengan permiso.

## Lectura

Downey (2020), secciones 4.8 y 4.9.

## Videos y recursos

- [Video del parcelador: recursión (lista de reproducción)](https://www.youtube.com/watch?v=cum3OrpURzc&list=PLkeaG1zpPTHhXOfy-mFbdqd1Zz4GnjcpC&index=23)

## Código en este repositorio

- [13. Torre de Hanói](../../13.%20Torre%20de%20Hanói)
- [14. Búsqueda Binaria](../../14.%20Búsqueda%20Binaria)
- [TorresHanoiGrafico](../../TorresHanoiGrafico)
- [MenuRecursividad](../../MenuRecursividad)
