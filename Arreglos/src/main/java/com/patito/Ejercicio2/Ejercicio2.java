package com.patito.Ejercicio2;

public class Ejercicio2 {
    public static void main(String[] args) {
        int[] arreglo = new int[100];
        
        int suma = 0;

        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = i+1;
            suma += arreglo[i];
        }

        double media = (double) suma / arreglo.length;

        System.out.println("La suma: " + suma);
        System.out.println("La media: " + media);
    }
}
