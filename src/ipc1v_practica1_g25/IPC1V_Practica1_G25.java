package ipc1v_practica1_g25;

import java.util.Scanner;

public class IPC1V_Practica1_G25 {

    static char[][] cabina = new char[20][6];

    public static void main(String[] args) {

        inicializarCabina();
        menuPrincipal();

    }

    public static void inicializarCabina() {

        for (int fila = 0; fila < 20; fila++) {

            for (int columna = 0; columna < 6; columna++) {

                cabina[fila][columna] = 'L';

            }

        }

    }

    public static void menuPrincipal() {

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n===== AERO-USAC =====");
            System.out.println("1. Venta Individual");
            System.out.println("2. Buscar Contiguos");
            System.out.println("3. Asignacion Automatica");
            System.out.println("4. Mostrar Cabina");
            System.out.println("5. Reporte");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Opcion 1");
                    break;

                case 2:
                    System.out.println("Opcion 2");
                    break;

                case 3:
                    System.out.println("Opcion 3");
                    break;

                case 4:
                    System.out.println("Opcion 4");
                    break;

                case 5:
                    System.out.println("Opcion 5");
                    break;

                case 6:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");

            }

        } while (opcion != 6);

    }

}
