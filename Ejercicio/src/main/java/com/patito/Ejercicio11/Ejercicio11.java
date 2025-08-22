package com.patito.Ejercicio11;

import javax.swing.*;
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingredsa una palabra");
        String texto = entrada.next();

        texto = texto.toLowerCase();

        char[] vocales = {'a', 'e', 'i', 'o', 'u'};

        int contador = 0;

        for (int i = 0; i < texto.length(); i++){
            for (int j = 0; j < vocales.length; j++){
                if (texto.charAt(i) == vocales[j]){
                    contador++;
                    break;
                }
            }
        }

        System.out.println("La palabara tiene " + contador + " vocales");

//        String algo = JOptionPane.showInputDialog(null, "Algo de texto", "JOptonPaneTitulo", JOptionPane.QUESTION_MESSAGE);
//        System.out.println(algo);
    }
}
