package com.patito.Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int min = 0;
        int max = 10;

        System.out.println("Ingresa una longitud de arreglos");
        int tamanio = entrada.nextInt();

        int[] numero = new int[tamanio];

        for (int i = 0; i < numero.length; i++) {
            numero[i] = generarNumero(min, max);
            System.out.println("El el número " + numero[i] + " está en la posición " + i);
        }
    }

    public static int generarNumero(int min, int max) {
        return (int) Math.floor(Math.random() * (max - (min + 1) + min));
    }
}
