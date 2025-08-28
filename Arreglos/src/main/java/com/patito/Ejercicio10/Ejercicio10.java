package com.patito.Ejercicio10;

import java.util.Arrays;

public class Ejercicio10 {
    public static void main(String[] args) {
        /*
        * Contexto.
        * Arrays.copyOfRange() sirve para copiar el contenido de un arreglo en un cierto rango.
        * Admite 3 parámetros:
        * arreglo -> es el arreglo del cual va a copiar
        * init -> indice de inicio (lo incluye)
        * end -> indice de fin (lo excluye)
        *
        * retorna un arrelo del mismo tipo del que se ingreso
        * */

        int[] arreglo = new int[10];

        Arrays.fill(arreglo, 1);

        int[] arreglo2 = Arrays.copyOfRange(arreglo, 3, 9);

        for (int i = 0; i < arreglo2.length; i++) {
            System.out.println(arreglo2[i]);
        }
    }
}
