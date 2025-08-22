package com.patito.Ejercicio8;

import java.util.Arrays;

public class Ejercicio8 {
    public static void main(String[] args) {
        int[] numeros = {0, 9, 1, 9}; // no son iguales

        // int[] numeros = {0, 0, 0}; // son iguales
        int[] auxiliar = new int[numeros.length];

        for (int i = 0, j = numeros.length-1; i < auxiliar.length; i++, j--) {
            auxiliar[i] = numeros[j];
            System.out.println(auxiliar[i]);
        }

        if (Arrays.equals(numeros, auxiliar)) {
            System.out.println("Son iguales");
        } else {
            System.out.println("No son iguales");
        }
    }
}
