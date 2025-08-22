package com.patito.Ejercicio23;

import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese un día de la semana");
        String dia = entrada.next();

        DiasSemana diasSemana = DiasSemana.valueOf(dia.toUpperCase());

        System.out.println(diasSemana.toString());
    }
}
