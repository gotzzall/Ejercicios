package com.patito.Ejercicio12;

import javax.swing.*;

public class Ejercicio12 {
    public static void main(String[] args) {
        String text = JOptionPane.showInputDialog(null, "Ingrese un numero", "Ejercicio 12", JOptionPane.INFORMATION_MESSAGE);

        String textoSinEspacios = "";

        for (int i = 0; i < text.length(); i++){
            if(text.charAt(i) != ' '){
                textoSinEspacios += text.charAt(i);
            }
        }

        System.out.println(textoSinEspacios);
    }
}
