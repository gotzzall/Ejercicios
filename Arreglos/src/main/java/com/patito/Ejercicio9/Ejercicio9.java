package com.patito.Ejercicio9;

import java.util.Arrays;

public class Ejercicio9 {
    public static void main(String[] args) {
        /*
        * Contexto.
        * Arrays.fill es una función que permite rellenar todo el arreglo con un valor.
        * Esta función acepta 4 parámetros:
        * arreglo -> acepta un arreglo de cualquier tipo
        * inicial -> es el ínice dentro del arreglo desde el cual se comienda a reemplazar (incluye la posición del índice)
        * fin -> es el último índice -1 hasta el que se aplicará el cambio o relleno (no incluye la posición del índice, por eso es -1)
        * valor -> es el valor que se va a incertar dentro del rango establecido.
        * */

        int[] arreglo = new int[10];

        Arrays.fill(arreglo, 20);

        Arrays.fill(arreglo, 3, arreglo.length, 11);

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
    }
}
