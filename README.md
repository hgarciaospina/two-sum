# Two Sum Problem - Java Implementation

## Descripción
Este proyecto implementa la solución al clásico problema **Two Sum**, el cual consiste en encontrar dos números dentro de una lista que sumen un valor objetivo (`target`).

La implementación devuelve **únicamente los índices** de los números que cumplen la condición.

---

## Lógica paso a paso

### Paso 1: Crear un mapa para registrar los números vistos
- Se utiliza un `HashMap<Integer, Integer>` para almacenar pares `(valor, índice)`.
- Esto permite verificar rápidamente si el número complementario que necesitamos ya fue visto.

### Paso 2: Recorrer el arreglo
- Para cada número `nums[i]`, calculamos `need = target - nums[i]`.
- Si `need` ya está en el mapa, significa que encontramos la pareja y retornamos los índices.
- Si no, guardamos el número actual en el mapa para futuras comparaciones.
- Si terminamos el bucle sin encontrar la suma, retornamos `null`.

---

## Ejemplos

### Mejor de los casos (pareja encontrada en la primera comparación)
**Entrada:**
```java
int[] listNumbers = {7, 2, 5};
int target = 9;
```
**Salida:**
```
Índices: 0 y 1 | Valores: 7 y 2
```

---

### Peor de los casos (pareja encontrada al final)
**Entrada:**
```java
int[] listNumbers = {1, 2, 3, 7, 8};
int target = 11;
```
**Salida:**
```
Índices: 2 y 4 | Valores: 3 y 8
```

---

### Sin solución
**Entrada:**
```java
int[] listNumbers = {1, 2, 4};
int target = 8;
```
**Salida:**
```
No se encontró solución.
```

---

## Función twoSum

```java
public static int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
        int need = target - nums[i];
        if (seen.containsKey(need)) {
            return new int[] { seen.get(need), i };
        }
        seen.put(nums[i], i);
    }
    return null;
}
```

---

---

##  Programa principal

```java
public class App {
    public static void main(String[] args) {
        int[] listNumbers = {1, 2, 3, 7, 8};
        int target = 11;


        int[] result = TwoSum.twoSum(listNumbers, target);

        // Imprime en una sola línea según exista o no solución
        out.println(
                result!= null
                        ?
                        "Índices: " + result[0] + " y " + result[1] +
                                " | Valores: " + listNumbers[result[0]] + " y " + listNumbers[result[1]]
                        : "No se encontró solución."
        );
    }
}
```

---


## Complejidad
- **Tiempo:** `O(n)`
- **Espacio:** `O(n)`

---

## Ejecución del programa
1. Compilar:
```bash
javac -d target/classes src/main/java/com/jikkosoft/twosum/*.java
```
2. Ejecutar:
```bash
java -cp target/classes com.jikkosoft.twosum.App
```
