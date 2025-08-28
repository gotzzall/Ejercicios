package com.patito.Ejercicio15;

public class Ejercicio15 {
    public static void main(String[] args) {
        int[] arreglo = {1, 432, 63, 23, 643, 33, 66};
        int[] nuevoArreglo = new int[arreglo.length];

        int contador = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] % 2 == 0 && arreglo[i] > 25) {
                nuevoArreglo[contador] = arreglo[i];
                contador ++;
            }
        }

        System.out.println("Vector original");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + ",");
        }

        System.out.println();

        if (contador == 0) {
            System.out.println("no se traspaso ningun valor");
        } else {
            System.out.println("Nuevo vector");
            for (int i = 0; i < nuevoArreglo.length; i++) {
                System.out.print(nuevoArreglo[i] + ",");
            }
        }
    }
}
