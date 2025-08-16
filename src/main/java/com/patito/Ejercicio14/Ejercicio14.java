package com.patito.Ejercicio14;

import javax.swing.*;

public class Ejercicio14 {
    public static void main(String[] args) {
        //Nota: esta version es de forma homemade porque no se usan funciones propias del lenguaje.

        String text = JOptionPane.showInputDialog(null, "ingresa una oración");

        String textResult = "";
        boolean isMayuscula;

        final int DIFERENCIA = 32;

        String[] opciones = {"mayusculas", "minusculas"};

        int eleccion = JOptionPane.showOptionDialog(
                null, // Sirve para la posición del elemento
                "Elige una opción", // Texto dentro del recuadro
                "mayusculas/minusculas", // Título del recuadro
                JOptionPane.DEFAULT_OPTION, // Este muestra los botones por default, cuando no se le agregan opciones
                JOptionPane.DEFAULT_OPTION, // Icono pequeño que aparece a lado del texto
                null, // Icono que se aparece en el recuadro, requere un objeto de tipo ImageIcon()
                opciones, // un arreglo de opciones, recibe objetos, no solo strings
                opciones[0]); // El valor inicial o por default

        isMayuscula = eleccion == JOptionPane.YES_OPTION; // Aquí es se usa una constante = 0, pero hacer referencia a la opción de la pocición 0.

        for (int i = 0; i < text.length(); i++){

            char caracterActual = text.charAt(i); // esto se hace para mantener un lugar donde se guarde el valor, para no hacer hardcode.

            if(isMayuscula){
                // Pasa algo curioso, la diferencia entre la a mayúscula y minúscula es de 32.
                // En este se verifica si el valor está en minúsculas mediante el char, que lo maneja en número del código ascii
                if (caracterActual >= 96 && caracterActual <= 122){
                    textResult += (char)(caracterActual-DIFERENCIA); // Al restar 32 lo convierte en mayúscula
                }else{
                    textResult += caracterActual; // En caso de que ya sea mayúscula, lo guarda.
                }
            } else {
                if (caracterActual >= 65 && caracterActual <= 90){
                    textResult += (char)(caracterActual+DIFERENCIA);
                }else{
                    textResult += caracterActual;
                }
            }
        }

        JOptionPane.showMessageDialog(
                null,
                textResult
        );
    }
}
