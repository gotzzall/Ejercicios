package com.patito.Ejercicio16;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa una palabra");
        String texto1 = entrada.next();

        System.out.println("Ingresa otra palabra");
        String texto2 = entrada.next();

//        Versión 1
//        if (texto1.equals(texto2)){
//            System.out.println("Son la misma frase");
//        } else {
//            System.out.println("Las frases son distitnas");
//        }

//        Versión 2, no importa si son mayúsculas o minusculas
//        if (texto2.equalsIgnoreCase(texto1)) {
//            System.out.println("Son la misma palabra");
//        } else {
//            System.out.println("Son distintas palabras");
//        }
    }
}
