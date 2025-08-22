package com.patito.Ejercicio20;

import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner entrada =  new Scanner(System.in);

        entrada.useDelimiter("\n");

        // macarena
        System.out.println("Ingresa una frase");
        String frase = entrada.next();

        // posición 1
        int primeraAparicion = frase.indexOf('a');

        System.out.println(primeraAparicion);

        // posición 3
        int segundaAparicion = frase.indexOf('a', primeraAparicion+1);

        System.out.println(segundaAparicion);
    }
}
