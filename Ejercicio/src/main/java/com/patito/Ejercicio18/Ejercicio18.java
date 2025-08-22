package com.patito.Ejercicio18;

import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // este se usado para leer texto separado por ciertos elementos
        // Se puede usar para leer datos como csv o cosas así.
        entrada.useDelimiter("\n");

        System.out.println("Ingresa una oración");
        String oracion = entrada.next();

        System.out.println(oracion);
    }
}
