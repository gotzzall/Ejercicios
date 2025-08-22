package com.patito.Ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        int[] abecedario = new int[91-65];
        Scanner entrada = new Scanner(System.in);

        for (int i = 65, indice = 0; i < 91; i++, indice++) {
            abecedario[indice] = i;
        }

        String cadena = "";

        do {
            System.out.println("Ingresa un número entre 0 y " + abecedario.length);
            int numero = entrada.nextInt();

            if (numero == -1) {
                break;
            }

            if (numero >= 0 && numero < abecedario.length) {
                cadena += (char)abecedario[numero];
            } else {
                System.out.println("Ingresa un número entre 0 y " + abecedario.length);
            }
        } while(true);

        System.out.println("El resultado es: " + cadena);
    }
}
