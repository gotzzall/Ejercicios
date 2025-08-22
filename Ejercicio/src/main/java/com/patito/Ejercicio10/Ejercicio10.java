package com.patito.Ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa un numero");
        int numero = entrada.nextInt();

        int contador = 0;
        while (numero != -1){
            contador++;

            System.out.println("Ingresa un número");
            numero = entrada.nextInt();
        }

        System.out.println("La suma total del contador es: " + contador);
    }
}
