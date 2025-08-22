package com.patito.Ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa una frase");
        String frase = entrada.nextLine();

        char[] caracteres = new char[frase.length()];

        for (int i = 0; i < frase.length(); i++) {
            caracteres[i] = frase.charAt(i);
            System.out.println(caracteres[i]);
        }
    }
}
