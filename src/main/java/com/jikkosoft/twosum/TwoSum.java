package com.jikkosoft.twosum;

import java.util.HashMap;
import java.util.Map;

import static java.lang.System.*;

public class TwoSum {
    /**
     * Devuelve solo los índices de dos números que suman target.
     * Retorna null si no hay solución.
     */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>(); // valor -> índice

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                // Retornamos ÚNICAMENTE los índices y salimos
                return new int[] { seen.get(need), i };
            }
            // Guardamos el actual para futuras iteraciones
            seen.put(nums[i], i);
            out.println("Mapa actual: " + seen.toString());
            out.println("----------------------------------");

        }
        return null;
    }
}