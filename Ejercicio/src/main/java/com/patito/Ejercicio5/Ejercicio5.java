package com.patito.Ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa un número");
        int x = entrada.nextInt();

        System.out.println("Ingresa otro número");
        int y = entrada.nextInt();

        if (x > y){
            System.out.println(x + " es mayor que " + y);
        } else if (x < y){
            System.out.println(x + " es menor que " + y);
        } else {
            System.out.println(x + " es igual que " + y);
        }
    }
}
