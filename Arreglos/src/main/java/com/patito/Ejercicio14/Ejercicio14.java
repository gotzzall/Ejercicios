package com.patito.Ejercicio14;

public class Ejercicio14 {
    public static void main(String[] args) {
        // Constantes
        int min = 5;
        int max = 10;
        int arrayLenght = 6;

        if (max < min) {
            int aux = min;
            min = max;
            max = aux;
        }

        if ((max - min) >= (arrayLenght - 1)) {
            int numeroDeElementosIngresados = 0;
            int[] arreglo = new int[arrayLenght];

            while (numeroDeElementosIngresados < arrayLenght) {
                int numeroAleatorio = generarNumeroAleatorio(min, max);
                boolean numeroEncontrado = false;

                for (int i = 0; i < arreglo.length; i++) {
                    if (arreglo[i] == numeroAleatorio) {
                        numeroEncontrado = true;
                    }
                }

                if (numeroEncontrado) {
                    System.out.println("El número fue encontrado");
                } else {
                    arreglo[numeroDeElementosIngresados++] = numeroAleatorio;
                }
            }
            for (int i = 0; i < arreglo.length; i++) {
                System.out.println(arreglo[i]);
            }
        } else {
            System.out.println("No se pudo generar");
        }
    }

    public static int generarNumeroAleatorio(int min, int max) {
        return (int)Math.floor(Math.random() * (max - (min + 1) + min));
    }
}
