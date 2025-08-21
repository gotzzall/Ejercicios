package com.patito.Ejercicio28;

import java.util.Scanner;

public class Ejercicio28 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numAdivinar = 0;
        int[] digitos;
        boolean cifrasRepetidas = false;

        do {
            numAdivinar = numeroRandom(1000, 9999); // Genear un número random de 4 cifras
            digitos = devuelveDigitos(numAdivinar); // Devuelve un arreglo con cada dígito en una posición
            cifrasRepetidas = elementoRepetido(digitos); // Devuelve un verdadero si hay valores repetidos
        } while (cifrasRepetidas); // Se hace un búcle hasta que no haya valores repetidos

        // Hasta aquí hay un número random con 4 cifras y ningua de las cifras se repiten

        boolean fin = false;

        while (!fin){
            System.out.println("Inresa un número");
            int numeroUsuario = entrada.nextInt(); // Se ingresa un número por consola

            int[] digitosUsuario = devuelveDigitos(numeroUsuario); // Retorna un arreglo con un dígito en cada posición

            if (digitosUsuario.length != 4){ // Verifica que el número ingresado tenga 4 dígitos
                System.out.println("Solo números de 4 cifras");
            } else {
                int toros = numeroDeElementosRepetidosMismaPosicion(digitosUsuario, digitos); // Devuelve cuantos números están repeitdos en la misma posición
                int vacas = numeroDeElementosRepetidosEnDistintaPosicion(digitosUsuario, digitos); // Devuelve cuantos números hay repetidos que no estén en la misma posición
                System.out.println(toros + " T " + vacas + " V ");

                // Hasta aquí se tiene dos variables
                // Toros representa los la cantidad de números repetidos, que comparten posición en ambos arreglos de dígitos, el del usuario y el generado
                // Vacas representa los números repetidos que no comparten posición en ambos arreglos.

                if (toros == digitos.length){ // Compara en caso de que el valor de toros sea igual a la longitud del arreglo de dígitos del número generado
                    fin = true; // En caso de que sea verdad, significa que todos los dígitos se encuentran en la misma posición, por lo tanto, es el mismo número
                    System.out.println("Has acabado");
                }
            }
        }
    }

    public static int[] invertirArray(int[] array){
        /*
        * Aqui pasa algo curioso en el for. Primero, se recorre el arreglo que viene, que está inverso,
        * y se crea un arreglo para almacenarlo, el ejercicio recorre de forma inversa el arreglo temporal y
        * recorre de forma normal el que viene, se puede hacer al revés, pero da igual.
        *
        * El caso curioso del for, el for se divide en tres partes (inicializacion, condición, actualización)
        * en inicialización se puede inicializar más de una variable, dividida por comas; en condición se tienen que usar conectores lógicos
        * y en actualización, igual, varias pero divididas en cómas.
        * for (int i = 0, j = 10, k = 20; i < j; i++, j--, k--) {...}
        *
        * ¿cómo funciona?
        * las variables se utilizan, acutalizan al mismo tiempo, todas. por lo que se pueden hacer "semi bucles por separados", para
        * cada cosa.
        * */
        int[] temporal = new int[array.length];
        for (int i = temporal.length - 1, j = 0; i >= 0; i--, j++) {
            temporal[i] = array[j];
        }
        return temporal;
    }

    public static int[] devuelveDigitos(int numeroInicial){
        /*
        * El proceso es, utiliza el principio de contar dígitos, con la diferencia que
        * resta el número que queda de la división, del numero inicial, después va cambiado
        * recorriendo cada dígito. El problema es que retorna los dígitos a la inversa,
        * en lugar de dar 1,2 da 2,1
        * */
        int numero = numeroInicial;
        // | | |
        int[] digitos = new int[contadorDigitos(numeroInicial)];
        int numeroSolo;
        // 20 | 2
        for (int i = 0; numeroInicial > 0; i++){
            numero /= 10; // 20/10=2 | 2/10=0.2 ... =0 por se un int
            numeroSolo = numeroInicial - (numero * 10); // 20-(2*10)=0 | 2-(0*10)=2
            digitos[i] = numeroSolo; // 0 | 2
            numeroInicial= numero; // 2 | 0
        }

        return digitos;
    }

    public static int numeroRandom(int min, int max){
        // Math.random() retorna un número decimal entre 0 y < 1.
        // se una el max - min para multiplicar y subir de . a unidades o decenas
        // se le suma el 1 porque, como el límite es 0.9... nunca habrá un 10 0 100.
        // El Math.floor es para i /= 10redondear al minimo más cercano, si esta en .5 retorno al entreo, pero si se pasa
        // devuelve el siguiente número, así da 10 o 100
        return (int) Math.floor(Math.random() * (max - min + 1) + min);
    }

    public static int contadorDigitos(int numero){
        /*
        * Lo que hace para saber la cantidad de dígitos es dividir entre 10 cada número pero, ¿por qué?
        * lo que hac es ver los dígitos, del 0 al 9, solo hay un dígito, 10 son 2 dígitos, 100 son 3 dígitos.
        * es una multiplicación por 10. Entonces, eso aumenta la cantidad de dígitos, pero para saber de cuantos dígitos
        * se conforma, se hace el procedimiento inverso. Dividir entre 10 permite ir disminuyendo los dígitos, y con un
        * contador, podemas saber cuanto se disminuyo, lo que es igual al número de dígitos.
        *
        * Usa el > 0 porque, cuando la cifra tiene 1 dígito, solo se debe contar 1, por lo tanto 2 / 10 = 0.2
        * */

        int contador = 0;

        if (numero == 0){
            contador = 1;
        } else {
            for (int i = Math.abs(numero); i > 0; i /= 10){
                contador ++;
            }
        }

        return contador;
    }

    public static boolean elementoRepetido(int[] array){
        /*
        * Esto es un proceso sencillo, donde se va recorrinedo cada elemento y a su vez,
        * se hace otro búcle para comparar con el número siguiente, hasta el fin del arreglo.
        * */
        for (int i = 0; i < array.length; i++){
            for (int j = i+1; j < array.length; j++){
                if (array[i] == array[j]){
                    return true;
                }
            }
        }
        return false;
    }

    public static int numeroDeElementosRepetidosMismaPosicion(int[] array1, int[] array2){
        /*
        * Varifica primero si los arreglos son de la misma longitud.
        * Despúes, con un búcle sencillo va posción por posición.
        * */
        if (array1.length != array2.length){
            return -1;
        }

        int repetido = 0;

        for (int i = 0; i < array2.length; i++){
            if(array1[i] == array2[i]){
                repetido ++;
            }
        }

        return repetido;
    }

    public static int numeroDeElementosRepetidosEnDistintaPosicion(int[] array1, int[] array2){
        /*
        * Por cada elemento del primer arreglo, recorre el segundo arreglo, búscando elementos repetidos
        * Con la condición se evita encontrar elementos que estén en la misma posición.
        * */
        int contador = 0;

        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (i != j && array1[i] == array2[j]){
                    contador ++;
                }
            }
        }

        return contador;
    }
}
