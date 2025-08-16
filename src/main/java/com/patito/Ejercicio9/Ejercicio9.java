package com.patito.Ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero = 0;

        do {
            System.out.println("Ingresa un número mayor a 1");
            numero = entrada.nextInt();
        } while (numero <= 1);

        int suma = 0;

        for (int i = 1; i <= numero; i++){
            suma += i;
        }

        System.out.println("El total de la suma es: " + suma);
    }
}
