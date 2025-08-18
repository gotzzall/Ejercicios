package com.patito.Ejercicio24;

import com.patito.Ejercicio23.DiasSemana;

import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa el total de días del mes");
        int totalDias = entrada.nextInt();

        Mes[] mes = Mes.values();

//        for (int i = 0; i < mes.length; i++){
//            if (mes[i].getDiasDelMes() == totalDias){
//                System.out.println(mes[i].toString());
//            }
//        }

        for (Mes item : mes){
            if(item.getDiasDelMes() == totalDias){
                System.out.println(item);
            }
        }
    }
}
