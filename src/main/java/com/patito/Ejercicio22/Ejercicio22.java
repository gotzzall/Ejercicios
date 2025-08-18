package com.patito.Ejercicio22;

import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingresa un día de la semana");
        String dia = entrada.next();

        DiasSemana diasSemana = DiasSemana.valueOf(dia.toUpperCase());

        switch (diasSemana) {
            case LUNES:
            case MARTES:
            case MIERCOLES:
            case JUEVES:
            case VIERNES:
                System.out.println("El día " + diasSemana.name().toLowerCase() + " es laborable");
                break;
            case SABADO:
            case DOMINGO:
                System.out.println("El día " + diasSemana.name().toLowerCase() + " no es laborable");
                break;
        }
    }
}
