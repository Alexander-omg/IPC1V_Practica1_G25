package ipc1v_practica1_g25;

import java.util.Scanner;

public class MATRIZ {

    static String[][] cabina = new String[20][6];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        inicializarCabina();

        mostrarCabina();

        reservarAsiento();

        mostrarCabina();
    }

    //Inicializar cabina
    public static void inicializarCabina() {

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 6; j++) {
                cabina[i][j] = "L";
            }
        }
    }

    // Mostrar cabina con A-F y pasillo C-D
    public static void mostrarCabina() {

        System.out.print("\t");
        char letra = 'A';

        for (int j = 0; j < 6; j++) {
            System.out.print(letra + " ");
            letra++;

            if (j == 2) {
                System.out.print("  "); // espacio pasillo
            }
        }

        System.out.println();

        for (int i = 0; i < 20; i++) {

            System.out.print(i + "\t");

            for (int j = 0; j < 6; j++) {

                System.out.print(cabina[i][j] + " ");

                if (j == 2) {
                    System.out.print("|| ");
                }
            }

            System.out.println();
        }
    }

    // Reservar asiento
    public static void reservarAsiento() {

        System.out.println("\n--- RESERVAR ASIENTO ---");

        System.out.print("Fila (0-19): ");
        int fila = sc.nextInt();

        System.out.print("Columna (A-F): ");
        char colLetra = sc.next().toUpperCase().charAt(0);

        int col = colLetra - 'A'; // convertir letra a número

        if (fila < 0 || fila >= 20 || col < 0 || col >= 6) {
            System.out.println("Posicion invalida");
            return;
        }

        if (cabina[fila][col].equals("L")) {
            cabina[fila][col] = "O";
            System.out.println("Asiento reservado correctamente");
        } else {
            System.out.println("Ese asiento ya esta ocupado");
        }
    }
}