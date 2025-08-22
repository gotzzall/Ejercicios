package com.patito.Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese un tamaño");
        int tamanio = entrada.nextInt();
        
        int[] numeros = new int[tamanio];

        int numero;

        for (int i = 0; i < numeros.length; i++) {
            while (true) {
                System.out.println("Ingresa un número");
                numero = entrada.nextInt();

                if (numero >= 0 && numero <= 10) {
                    break;
                }

                System.out.println("Solo números entre 0 y 10");
            }

            numeros[i] = numero;
        }

        System.out.println("Estos son los números elegidos");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
    }
}
