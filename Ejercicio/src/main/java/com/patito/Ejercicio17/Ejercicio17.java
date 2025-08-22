package com.patito.Ejercicio17;

public class Ejercicio17 {
    public static void main(String[] args) {
        String oracion = "Hola mundo";

        // Regresa una subcadena a partir del índice indicado
        // inicia a partir del indice indicado, hasta el final
        System.out.println(oracion.substring(5));

        // Es el índice en el que inicia, el el índice final es el deseado -1
        // a pesar de que la o está en la posición 9, para que se pinte se necesita
        // colocar una posición más
        System.out.println(oracion.substring(5, 10));
    }
}
