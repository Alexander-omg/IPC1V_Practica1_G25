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
    //mostrar la cabina()
    public static void mostrarCabina() {

        System.out.println("\n===== CABINA DEL AVION =====");
        System.out.println("      A   B   C   D   E   F");

        for (int fila = 0; fila < 20; fila++) {

            System.out.printf("%2d -> ", fila + 1);

            for (int columna = 0; columna < 6; columna++) {

                System.out.print("[" + cabina[fila][columna] + "] ");

            }

            System.out.println();
        }
    }
      //asientos continuos()
    public static void buscarContiguos() {

        boolean encontrado = false;

        for (int fila = 0; fila < 20 && !encontrado; fila++) {

            // A-B
            if (cabina[fila][0] == 'L' && cabina[fila][1] == 'L') {

                System.out.println("Asientos contiguos encontrados: A"
                        + (fila + 1) + " y B" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }

            // B-C
            else if (cabina[fila][1] == 'L' && cabina[fila][2] == 'L') {

                System.out.println("Asientos contiguos encontrados: B"
                        + (fila + 1) + " y C" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }

            // D-E
            else if (cabina[fila][3] == 'L' && cabina[fila][4] == 'L') {

                System.out.println("Asientos contiguos encontrados: D"
                        + (fila + 1) + " y E" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }

            // E-F
            else if (cabina[fila][4] == 'L' && cabina[fila][5] == 'L') {

                System.out.println("Asientos contiguos encontrados: E"
                        + (fila + 1) + " y F" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }
        }

        if (!encontrado) {

            System.out.println("No se encontraron 2 asientos contiguos disponibles.");
        }
    }
     //asientos asignados
    public static void asignacionAutomatica() {

    boolean encontrado = false;

    char[] letras = {'A', 'B', 'C', 'D', 'E', 'F'};

    for (int fila = 0; fila < 20 && !encontrado; fila++) {

        for (int columna = 0; columna < 6 && !encontrado; columna++) {

            if (cabina[fila][columna] == 'L') {

                cabina[fila][columna] = 'X';

                System.out.println("Asiento asignado: "
                        + letras[columna] + (fila + 1));

                encontrado = true;
            }
        }
    }

    if (!encontrado) {

        System.out.println("No hay asientos disponibles.");
    }
}
    //reporte del vuelo
    public static void reporte() {

    int ocupados = 0;
    int libres = 0;

    for (int fila = 0; fila < 20; fila++) {

        for (int columna = 0; columna < 6; columna++) {

            if (cabina[fila][columna] == 'X') {
                ocupados++;
            } else {
                libres++;
            }

        }
    }

    double porcentaje = (ocupados * 100.0) / 120;

    System.out.println("\n===== REPORTE DEL VUELO =====");
    System.out.println("Asientos ocupados: " + ocupados);
    System.out.println("Asientos libres: " + libres);
    System.out.printf("Porcentaje de ocupacion: %.2f%%\n", porcentaje);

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
                    buscarContiguos();
                    break;

                case 3:
                    asignacionAutomatica();
                    break;

                case 4:
                    mostrarCabina();
                    break;

                case 5:
                    reporte();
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