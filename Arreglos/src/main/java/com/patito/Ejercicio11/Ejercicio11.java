package com.patito.Ejercicio11;

import java.util.Arrays;

public class Ejercicio11 {
    public static void main(String[] args) {
        /*
        * Contexto.
        * Array.equals() sirve para saber si dos arreglos son iguales, si contienen el mismo tamaño
        * y si tienen los mismos elementos en el mismo orden.
        *
        * Admite 2 parámetros:
        * arreglo1 -> es un arreglo que se va a comparar
        * arreglo2 -> es el otro arreglo que se va a comparar
        *
        * Retorna un true o false
        * */

        int[] arreglo1 = new int[10];
        int[] arreglo2 = new int[10];

        Arrays.fill(arreglo1, 2);

        if (Arrays.equals(arreglo1, arreglo2)) {
            System.out.println("Los arreglos son iguales");
        } else {
            System.out.println("Los arreglos no son iguales");
        }
    }
}
