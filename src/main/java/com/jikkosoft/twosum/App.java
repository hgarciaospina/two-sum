package com.jikkosoft.twosum;

import static java.lang.System.*;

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