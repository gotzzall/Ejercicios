package com.patito.Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa una letra");
        int numero = entrada.nextInt();

        System.out.println("el caracter de ese número: " + (char)numero);
    }
}
