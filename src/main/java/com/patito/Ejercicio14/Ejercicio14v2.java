package com.patito.Ejercicio14;

import javax.swing.*;

public class Ejercicio14v2 {
    public static void main(String[] args) {

        // Esta es la versión 2, utilizando funciones de tipo uppercase o lowercase

        String text = JOptionPane.showInputDialog(
                null,
                "Ingresa tu palabra",
                "Titulo",
                JOptionPane.DEFAULT_OPTION // Esto es para el ícono
        );

        String[] opciones = {"mayuscula", "minuscula"};

        int seleccion = JOptionPane.showOptionDialog(
                null,
                "¿Mayúscula o minúscula?",
                "Convertidor",
                0,
                0,
                null,
                opciones,
                opciones[0]
        );

        boolean isUppercase = seleccion == 0;

        if (isUppercase){
            text = text.toUpperCase();
        }else{
            text = text.toLowerCase();
        }

        JOptionPane.showMessageDialog(null, text);
    }
}
