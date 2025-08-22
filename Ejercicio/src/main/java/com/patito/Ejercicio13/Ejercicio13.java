package com.patito.Ejercicio13;

import javax.swing.*;

public class Ejercicio13 {
    public static void main(String[] args) {
        boolean flag = true;
        String conjunto = "";
        do {
            String texto = JOptionPane.showInputDialog(null, "Ingrese un texto, vacio para salir");
            if(texto.isEmpty()){
                flag = false;
                break;
            }
            conjunto += texto;
        }while (flag);

        JOptionPane.showMessageDialog(null, conjunto);
    }
}