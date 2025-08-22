package com.patito.Ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa un número");
        int x = entrada.nextInt();

        if (x % 2 == 0){
           System.out.println("El número es par");
        } else {
            System.out.println("El número es impar");
        }
    }
}
