# Two Sum Problem - Java Implementation

## Descripción
Este proyecto implementa la solución al clásico problema **Two Sum**, que consiste en encontrar dos números dentro de una lista que sumen un valor objetivo (`target`).  
La implementación devuelve **únicamente los índices** de los números que cumplen la condición.

---

## Lógica paso a paso
1. Usamos un `HashMap<Integer, Integer>` para mapear valor → índice.
2. Recorremos el arreglo; para cada `nums[i]` calculamos `need = target - nums[i]`.
3. Si `need` ya está en el mapa, devolvemos los índices; si no, guardamos `nums[i]` con su índice.
4. Si finaliza el bucle sin encontrar pareja, retornamos `null`.

---

## Ejemplos

### Mejor de los casos
**Entrada:**
``` java
int[] listNumbers = {7, 2, 5};
int target = 9;
```
**Salida:**
```
Índices: 0 y 1 | Valores: 7 y 2
```

### Peor de los casos
**Entrada:**
``` java
int[] listNumbers = {1, 2, 3, 7, 8};
int target = 11;
```
**Salida:**
```
Índices: 2 y 4 | Valores: 3 y 8
```

### Sin solución
**Entrada:**
``` java
int[] listNumbers = {1, 2, 4};
int target = 8;
```
**Salida:**
```
No se encontró solución.
```

---

### TwoSum.java
``` java
package com.jikkosoft.twosum;

import java.util.HashMap;
import java.util.Map;

import static java.lang.System.*;


/**
 * TwoSum: solución clásica usando un HashMap para obtener O(n) tiempo.
 */
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[] { seen.get(need), i };
            }
            seen.put(nums[i], i);
            out.println("Mapa actual: " + seen.toString());
            out.println("----------------------------------");
            
        }
        return null;
    }
}
```

### App.java
``` java
package com.jikkosoft.twosum;

import static java.lang.System.out;

/**
 * Programa principal de ejemplo.
 */
public class App {
    public static void main(String[] args) {
        int[] listNumbers = {1, 2, 3, 7, 8};
        int target = 11;

        int[] result = TwoSum.twoSum(listNumbers, target);

        out.println(
            result != null
                ? "Índices: " + result[0] + " y " + result[1] + " | Valores: " + listNumbers[result[0]] + " y " + listNumbers[result[1]]
                : "No se encontró solución."
        );
    }
}
```


## Ejecución del programa (desde la raíz del proyecto)
Todos los siguientes comandos **se deben ejecutar desde la raíz del proyecto**. Ejemplo de prompt esperado:

```
D:\test-jikkosoft\TwoSum>
```

1. Compilar (usar UTF-8 para evitar errores con tildes):
```bash
javac -encoding UTF-8 -d target/classes src/main/java/com/jikkosoft/twosum/*.java
```

2. Ejecutar:
```bash
java -cp target/classes com.jikkosoft.twosum.App
```

## Complejidad
- **Tiempo:** O(n)
- **Espacio:** O(n)

---

## Salida esperada
```
Índices: 2 y 4 | Valores: 3 y 8
```
