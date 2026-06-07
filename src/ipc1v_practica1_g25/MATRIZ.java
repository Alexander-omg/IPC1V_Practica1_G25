package ipc1v_practica1_g25;

import java.util.Scanner;

public class MATRIZ {

    static String[][] cabina = new String[20][6];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        inicializarCabina();

        mostrarCabina();

        venderAsiento();

        System.out.println("\nCABINA ACTUALIZADA:");
        mostrarCabina();
    }

    public static void inicializarCabina() {

        for (int fila = 0; fila < 20; fila++) {
            for (int columna = 0; columna < 6; columna++) {
                cabina[fila][columna] = "L";
            }
        }
    }

    public static void mostrarCabina() {

        System.out.print("      ");

        for (char letra = 'A'; letra <= 'F'; letra++) {

            System.out.print(letra + " ");

            if (letra == 'C') {     //pasillo
                System.out.print("  ");
            }
        }

        System.out.println();

        for (int fila = 0; fila < 20; fila++) {

            System.out.printf("%2d    ", fila + 1);

            for (int columna = 0; columna < 6; columna++) {

                System.out.print(cabina[fila][columna] + " ");

                if (columna == 2) {
                    System.out.print("|| ");
                }
            }

            System.out.println();
        }
    }

    public static int[] convertirAsiento(String asiento) {

        asiento = asiento.toUpperCase();

        char letra = asiento.charAt(0);

        int columna = letra - 'A';

        int fila = Integer.parseInt(asiento.substring(1)) - 1;

        return new int[]{fila, columna};
    }

    public static boolean esVIP(int fila) {

        return fila >= 0 && fila <= 4;
    }

    public static void venderAsiento() {

        System.out.print("\nIngrese asiento (Ej: C3): ");
        String asiento = sc.next();

        int[] posicion = convertirAsiento(asiento);

        int fila = posicion[0];
        int columna = posicion[1];

        if (fila < 0 || fila >= 20 || columna < 0 || columna >= 6) {

            System.out.println("Asiento invalido.");
            return;
        }

        if (esVIP(fila)) {

            venderVIP(fila, columna);

        } else {

            if (cabina[fila][columna].equals("L")) {

                cabina[fila][columna] = "X";
                System.out.println("Venta realizada correctamente.");

            } else {

                System.out.println("El asiento no esta disponible.");
            }
        }
    }

    public static void venderVIP(int fila, int columna) {

        if (!cabina[fila][columna].equals("L")) {

            System.out.println("El asiento no esta disponible.");
            return;
        }

        // Verificar asiento adelante
        if (fila > 0) {

            if (!cabina[fila - 1][columna].equals("L")) {

                System.out.println("No se puede garantizar el distanciamiento.");
                return;
            }
        }

        // Verificar asiento atrás
        if (fila < 19) {

            if (!cabina[fila + 1][columna].equals("L")) {

                System.out.println("No se puede garantizar el distanciamiento.");
                return;
            }
        }

        // Vender asiento VIP
        cabina[fila][columna] = "X";

        // Bloquear adelante
        if (fila > 0) {
            cabina[fila - 1][columna] = "B";
        }

        // Bloquear atrás
        if (fila < 19) {
            cabina[fila + 1][columna] = "B";
        }

        System.out.println("Venta VIP realizada correctamente.");
    }
}