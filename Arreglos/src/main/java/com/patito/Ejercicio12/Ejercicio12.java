package com.patito.Ejercicio12;

import java.util.Arrays;

public class Ejercicio12 {
    public static void main(String[] args) {
        /*
        * Contexto
        * Arrays.sort() es una función que permite ordenar un arreglo.
        * Los parámetros que acepta son:
        * arreglo -> es el arreglo que se va a ordenas
        * inicio -> índice de donde se inicia el acomodo (lo incluye)
        * fin -> índice donde se desea que termine el acomodo (lo excluye)
        *
        * La función utiliza un método quicksort de 2 pivotes y, para objetos utiliza mergesort modificado
        * */

        int[] arreglo = llenarArreglo(new int[10]);

        // Arrays.sort(arreglo, 4, 10);
        Arrays.sort(arreglo);

        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
    }

    public static int generadorNumero(int min, int max) {
        return (int) Math.floor(Math.random() * (max - min + 1) + min);
    }

    public static int[] llenarArreglo(int[] arreglo) {
        /*
        * Esto fue un capricho mio.
        * Hice un algoritmo para llenar el arreglo con números que no se repitan.
        * 1. Recorre el arreglo
            * Se inicializa una variable para ver si hay algún número qu ese repita
            * Se reccore todo el arreglo, con un sub búcle
            *                En caso de que se encuentre un valor igual al generado
            *                      Salir del búcle
            * si el no hubo elementos repetidos entonces
            *   agregar valor al arreglo
            *   se suma 1
        * fin recorrido
        * */

        int min = 0;
        int max = 100;

        for (int i = 0; i < arreglo.length;) {
            boolean valorRepetido = false;
            int num = generadorNumero(min, max);
            for (int j = 0; j < i; j++) {
                if (arreglo[j] == num) {
                    valorRepetido = true;
                    break;
                }
            }
            if (!valorRepetido) {
                arreglo[i] = num;
                i++;
            }
        }
        return arreglo;
    }
}
