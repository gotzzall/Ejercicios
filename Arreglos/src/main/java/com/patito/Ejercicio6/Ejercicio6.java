package com.patito.Ejercicio6;

public class Ejercicio6 {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};
        int[] auxiliar = new int[numeros.length];

        for (int i = 0, j = numeros.length-1; i < numeros.length; i++, j--) {
            auxiliar[i] = numeros[j];
            System.out.println(auxiliar[i]);
        }

        numeros = auxiliar;
        auxiliar = null;

        System.out.println();

        for (int numero: numeros) {
            System.out.println(numero);
        }
    }
}
