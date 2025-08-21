package com.patito.Ejercicio27;

public class Ejercicio27 {
    public static void main(String[] args) throws InterruptedException {
        int hora = 0;
        int minuto = 0;
        int segundo = 5;

        while (!(hora == 0 && minuto == 0 && segundo == 0)){

            if (hora < 10){
                System.out.print("0" + hora);
            } else {
                System.out.print(hora);
            }

            System.out.print(":");

            if (minuto < 10){
                System.out.print("0" + minuto);
            } else {
                System.out.print(minuto);
            }

            System.out.print(":");

            if (segundo < 10){
                System.out.println("0" + segundo);
            } else {
                System.out.println(segundo);
            }

            if (segundo == 0){
                if (minuto == 0){
                    hora --;
                    minuto = 59;
                    segundo = 59;
                } else if(minuto != 0){
                    minuto --;
                    segundo = 59;
                }
            } else {
                segundo --;
            }

            Thread.sleep(1000);
        }

        System.out.println("00:00:00");
        System.out.println("Fin de la cuenta atrás");
    }
}
