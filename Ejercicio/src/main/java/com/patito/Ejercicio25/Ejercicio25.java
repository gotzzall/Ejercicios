package com.patito.Ejercicio25;

import java.util.Scanner;

public class Ejercicio25 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numeroDelUsuario = 0;
        int mayor = 0;
        int menor = 0;
        int suma = 0;
        double media;
        int contador = -1;
        int sumaPositivos = 0;
        int sumaNegativos = 0;

        do {
            if (mayor < numeroDelUsuario){
                mayor = numeroDelUsuario;
            }

            if (menor > numeroDelUsuario){
                menor = numeroDelUsuario;
            }

            suma += numeroDelUsuario;

            if (numeroDelUsuario >= 0){
                sumaPositivos += numeroDelUsuario;
            } else {
                sumaNegativos += numeroDelUsuario;
            }

            contador ++;

            System.out.println("Ingresa un numero, -1 para salir");
            numeroDelUsuario = entrada.nextInt();

        } while (numeroDelUsuario != -1);

        media = (double) suma / contador;

        System.out.println("Último número del usuario: " + numeroDelUsuario);
        System.out.println("Suma de números positivos: " + sumaPositivos);
        System.out.println("Suma de números negativos: " + sumaNegativos);
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        System.out.println("La suma total: " + suma);
        System.out.println("Media: " + media);
        System.out.println("Contador: " + contador);
    }
}
