package com.patito.Ejercicio21;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        boolean flag = true;

        do {
            System.out.println("Selecciona una opción: ");
            System.out.println();
            System.out.println("1. opción 1");
            System.out.println("2. opción 2");
            System.out.println("3. opción 3");
            System.out.println("4. opción 4");
            System.out.println("0. salir");

            try {
                int seleccion = entrada.nextInt();

                switch (seleccion) {
                    case 1:
                        System.out.println("Opción 1");
                        break;
                    case 2:
                        System.out.println("Opción 2");
                        break;
                    case 3:
                        System.out.println("Opción 3");
                        break;
                    case 4:
                        System.out.println("Opción 4");
                        break;
                    case 0:
                        flag = false;
                        break;
                    default:
                        System.out.println("Las opciones van desde 0 a 4");
                        break;
                }
            } catch (InputMismatchException ex) {
                System.out.println("Ingresa solo números");
                entrada.next(); // Esto ayuda a que no caiga en un bucle, como scanner solo tiene una letra,
                // next() permite limpiarlo, por así decirlo
            }
        } while(flag);
    }
}
