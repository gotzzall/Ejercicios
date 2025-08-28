package com.patito.Ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        /*
        * Se establece.
        * Hay 2 jugadores
        * Hay 2 contadores de puntaje
        * Se inicia en el turno 0
        * Lo máximo de errores son 6
        * Los caracteres válidos son el abcedario A-Z sin la Ñ
        *
        * Se pide el nombre del jugador por cada jugador, en total 2 jugadores
        *
        * Se pide una palabra secreta y un mensaje de error, sin espacios
        * Se pide una pista y un mensaje de error, sin espacios
        *
        * Se imprimen espacios
        *
        * Se pinta una representación de la palabra pero con guiones -
        *
        * Inicia el juego
        *
        * Imprime la pista.
        * Muestra la vista de puros guiones
        *
        * Se pide una palabra o una letra, también se ingresa un mensaje
        *
        * Si se ingresa una letra entonces
        *   Se verfica que sea una letra válida
        *   Si la letra ya fue añadida entonces
        *       Se muestra un mesaje que dice que escoga otra
        *   sino entonces
        *       Si la letra está en más de una posición entonces
        *           Se actualiza la vista de guiones y se coloca la palabra
        *       sino entonces
        *           Se cuenta como un error
        *           Se imprime un mensaje sobre las oportunidades que le quedan
        *      fin-si
        *   fin-si
        * sino entonces
        *   Si la palabra ingresada no es igual a la que tiene que adivinar entonces
        *       Se pierde un chance
        *       Se imprime un mensaje de error
        *   sino entonces
        *       Se descubre la palabra en guiones con la que si es
        *       Se imprime que es la palabra correcta
        *   fin-si
        * fin-si
        *
        * Si el contador de errores es mayor que cero entonces
        *   Se suma un punto al jugador
        *   Cambia el turno de jugador
        * sino entonces
        *   Se suma un punto al jugador que escribió la palabra
        * fin-si
        *
        * Se muestra el puntaje
        * Se reinicia el contador de errores
        *
        * */

        Scanner entrada = new Scanner(System.in);
        entrada.useDelimiter("\n");

        final int PUNTUACION_SUPERAR = 3;
        final int NUMERO_ERRORES = 6;
        final int NUMERO_JUGADORES = 2;
        final int NUMERO_CARACTERES = 26;

        String[] jugadores = new String[NUMERO_JUGADORES];
        int[] puntos = new int[NUMERO_JUGADORES];
        int turno = 0;
        int numeroErrores = NUMERO_ERRORES;
        String palabraElegida;
        String pista;
        String palabraAdivinar;
        String palabraUsuario;
        char[] abecedario = generarCaracteres();
        boolean[] caracteresIngresados = new boolean[NUMERO_CARACTERES];

        // Ingresa el nombre de los jugadores por consola
        for (int i = 0; i < jugadores.length; i++) {
            jugadores[i] = pedirTextoPorConsola(entrada, "Ingresa tu nombre, jugador " + (i+1));
        }

        // Si el puntaje se igualó o superó se termina el juego
        while (!fin(puntos, PUNTUACION_SUPERAR)) {
            palabraElegida = validarTexto(
                    entrada,
                    "Escribe una palabra sin espacio, jugador " + jugadores[turno],
                    "Escribe la palabra con caracteres, sin espacios y con logitud mayor a 1"
            );

            pista = validarTexto(
                    entrada,
                    "Escriba una pista sin espacios, jugador " + jugadores[turno],
                    "Escribe la palabra con caracteres, sin espacios y con logitud mayor a 1"
            );

            generarEspacios(30);

            palabraAdivinar = ocultarPalabra(palabraElegida);

            while (!esCorrectaLaPalabra(palabraElegida, palabraAdivinar) && numeroErrores > 0) {
                System.out.println("Pista: " + pista);
                mostrarPalabra(palabraAdivinar);
                mostrarLetrasRepetidas(abecedario, caracteresIngresados);

                palabraUsuario = pedirTextoPorConsola(
                        entrada,
                        "Ingresa una letra o palabra, jugador " + jugadores[turno]
                ).toLowerCase();

                if (palabraUsuario.length() == 1) {
                    if (Character.isAlphabetic(palabraUsuario.charAt(0))) {
                        if (caracterIntroducido(caracteresIngresados, palabraUsuario.charAt(0))) {
                            System.out.println("El caracter ya está puesto, elige otro");
                        } else if (contarCoincidencias(palabraElegida, palabraUsuario.charAt(0)) > 0) {
                                palabraAdivinar = mostrarCoincidencias(palabraElegida, palabraAdivinar, palabraUsuario.charAt(0));
                        } else {
                            numeroErrores --;
                            System.out.println("Te quedan " + numeroErrores + " oportunidades");
                        }
                        registrarCaracteresInsertados(caracteresIngresados, palabraUsuario.charAt(0));
                    }
                } else if (!esCorrectaLaPalabra(palabraElegida, palabraUsuario)){
                    numeroErrores --;
                    System.out.println("Te quedan " + numeroErrores + " oportunidades");
                } else {
                    palabraAdivinar = palabraUsuario;
                    System.out.println("Haz acertado de forma correcta");
                }
            }

            if (numeroErrores > 0) {
                agregarPuntosAlOtroJugador(puntos, 1, turno);
                turno = cambiarTurno(turno, NUMERO_JUGADORES-1);
            } else {
                puntos[turno] ++;
            }

            mostrarPuntuacion(jugadores, puntos);
            numeroErrores = NUMERO_ERRORES;
            registrarCaracteresInsertados(caracteresIngresados);
        }
        mostrarGanador(puntos, jugadores, PUNTUACION_SUPERAR);
        System.out.println("FIN");
    }

    // Genera un arreglo con las letras del abecedario en cada posición, sin la ñ
    public static char[] generarCaracteres() {
        char[] caracteres = new char[26];

        for (int i = 0, j = 97; i < caracteres.length; i++, j++) {
            caracteres[i] = (char) j;
        }

        return caracteres;
    }

    // Pide el texto por consola
    public static String pedirTextoPorConsola(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        return entrada.next();
    }

    // Valida si el puntaje fue superado en alguna ronda
    public static boolean fin(int puntos[], int puntosSuperar) {
        for (int i = 0; i < puntos.length; i++) {
            if (puntos[i] >= puntosSuperar) {
                return true;
            }
        }

        return false;
    }

    // Valida el texto que entra por consola
    public static String validarTexto(Scanner entrada, String mensaje, String mensajeError) {
        String palabra;
        boolean correcto;

        do {
            correcto = true;
            palabra = pedirTextoPorConsola(entrada, mensaje).toLowerCase();
            if (!(esCaracterValido(palabra) || palabra.length() <= 1)) {
                System.out.println(mensajeError);
                correcto = false;
            }
        } while(!correcto);

        return palabra;
    }

    // Valida si la palabra tiene caracteres válidos o inválidos
    public static boolean esCaracterValido(String palabra) {
        char caracter;
        for (int i = 0; i < palabra.length(); i++) {
            caracter = palabra.charAt(i);
            if (Character.isAlphabetic(caracter)) {
                return true;
            }
        }

        return false;
    }

    // Genera espacios para que no se vea la respuesta
    public static void generarEspacios(int cantidadEspacios) {
        for (int i = 0; i < cantidadEspacios; i++) {
            System.out.println("\n");
        }
    }

    // Oculta la palabra mediante guiones
    public static String ocultarPalabra(String palabra) {
        String palabraOculta = "";

        for (int i = 0; i < palabra.length(); i++) {
            palabraOculta += "_";
        }

        return palabraOculta;
    }

    // Verifica si la palabra del usuario es la misma que la palabra a adivinar
    public static boolean esCorrectaLaPalabra(String palabraBase, String palabraUsuario) {
        return palabraBase.equals(palabraUsuario);
    }

    // Muestra las palabras en pantalla, una a una
    public static void mostrarPalabra(String palabra) {
        for (int i = 0; i < palabra.length(); i++) {
            System.out.print(palabra.charAt(i) + "");
        }

        System.out.println();
    }

    // Muestra las letras que ya fueron ingresadas
    public static void mostrarLetrasRepetidas(char[] abcedario, boolean[] caracteresIngresados) {
        System.out.print("Repetidos");
        for (int i = 0; i < caracteresIngresados.length; i++) {
            if (caracteresIngresados[i]) {
                System.out.print(abcedario[i]);
            }
        }
        System.out.println();
    }

    // Esto es para saber que caracter se ingreso, utilizando los valores de la tabla ASCII
    public static boolean caracterIntroducido(boolean[] caracteresInsertados, char caracter) {
        return caracteresInsertados[caracter-'a'];
    }

    // Cuenta cuantas coincidencia hay con la letra de se ingreso y la palabra original
    public static int contarCoincidencias(String fraseOriginal, char letra) {
        int coincidencias = 0;

        for (int i = 0; i < fraseOriginal.length(); i++) {
            if(fraseOriginal.charAt(i) == letra) {
                coincidencias ++;
            }
        }

        return coincidencias;
    }

    // Este muestra las coincidencia, en el juego muestra los lugares que ocupa la letra que adivinaste, en la palabra
    public static String mostrarCoincidencias(String fraseOriginal, String fraseOculta, char caracter) {
        String coincidencias = "";
        for (int i = 0; i < fraseOriginal.length(); i++) {
            if (fraseOriginal.charAt(i) == caracter) {
                coincidencias += caracter;
            } else {
                coincidencias += fraseOculta.charAt(i);
            }
        }

        return coincidencias;
    }

    // Registra que caracter fue ingresado, en la lista booleana del abecedario.
    public static void registrarCaracteresInsertados(boolean[] caracteresIngresados, char caracter) {
        caracteresIngresados[caracter - 'a'] = true;
    }

    public static void registrarCaracteresInsertados(boolean[] caracteresIngresados) {
        for (int i = 0; i < caracteresIngresados.length; i++) {
            caracteresIngresados[i] = false;
        }
    }

    // Agrega el punto al otro jugador
    public static void agregarPuntosAlOtroJugador(int[] puntos, int cantidadPuntos, int turno) {
        for (int i = 0; i < puntos.length; i++) {
            if (i != turno) {
                puntos[i] = cantidadPuntos;
            }
        }
    }

    // Este se encarga de cambiar el turno actual, con base al limite total de jugadores
    public static int cambiarTurno(int turnoActual, int totalJugadores) {
        if (turnoActual == totalJugadores) {
            return 0;
        } else {
            return ++turnoActual; // Esto se llama pre-incremento el proceso es, primero lo incrementa y después lo devuleve
        }
    }
    
    public static void mostrarPuntuacion(String[] jugadores, int[] puntuacion) {
        for (int i = 0; i < jugadores.length; i++) {
            System.out.println("Jugador: " + jugadores[i] + " puntuación: " + puntuacion[i]);
        }
        System.out.println();
    }

    public static void mostrarGanador(int[] puntos, String[] jugadores, int puntuacionMaxima) {
        int indiceGanador = 0;
        for (int i = 0; i < puntos.length; i++) {
            if (puntos[i] >= puntuacionMaxima) {
                indiceGanador = i;
                break;
            }
        }

        System.out.println("El ganador es: " + jugadores[indiceGanador]);
    }
}
