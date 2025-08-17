package com.patito.Ejercicio19;

import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Se configura para que el token (pedazo de texto) se divida por enters
        entrada.useDelimiter("\n");

        System.out.println("Ingresa una frase");
        String frase = entrada.next();

        String fraseCambiada = frase.replace('e', 'z');
        String fraseCambiada2 = fraseCambiada.replace('a', 'x');
        String fraseCambiada3 = fraseCambiada2.replace('o', '+');

        System.out.println(fraseCambiada3);
    }
}
