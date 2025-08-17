package com.patito.Ejercicio18;

import java.util.Scanner;

public class Ejercicio185 {
    public static void main(String[] args) {
        String data = "uno|dos|tres";

        Scanner entrada = new Scanner(data);
        entrada.useDelimiter("\\|"); // utiliza un regex

        System.out.println(entrada.next());

        /*
        * Un poco de información.
        * Scanner sirve para procesar texto.
        * al momento en que se coloca System.in quiere decir que el texto que se escribe en la terminal
        * se lamacena en un buffer y scanner puede acceder a el.
        *
        * Scanner lee el texto del buffer por tokens(pedazos de texto)
        * Cuando se coloca next(); manda el primer pedazo, separado por default por espcacios
        * y devuelve ese padazo, que es el que se guarda en una varialble.
        * Cuando se usa nextLine(), se toma todo el contenido del buffer como una cadena de texto, hasta que encuentra un
        * salto de línea.
        *
        * El useDelimiter() divide el texto en tokens, separados por el patrón regex.
        * */
    }
}
