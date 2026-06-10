package ipc1v_practica1_g25;

import java.util.Scanner;

public class IPC1V_Practica1_G25 {

    static String[][] cabina = new String[20][6];
    static int ingresos = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarCabina();
        menuPrincipal();
    }

    // =========================
    // INICIALIZAR Y MOSTRAR
    // =========================

    public static void inicializarCabina() {
        for (int fila = 0; fila < 20; fila++) {
            for (int columna = 0; columna < 6; columna++) {
                cabina[fila][columna] = "L";
            }
        }
    }

    public static void mostrarCabina() {

        System.out.println("\n===== CABINA DEL AVION =====");
        System.out.println("      A     B     C   ||   D     E     F");

        for (int fila = 0; fila < 20; fila++) {

            System.out.printf("%2d: ", fila + 1);

            System.out.print("[" + cabina[fila][0] + "] ");
            System.out.print("[" + cabina[fila][1] + "] ");
            System.out.print("[" + cabina[fila][2] + "] ");
            System.out.print("|| ");
            System.out.print("[" + cabina[fila][3] + "] ");
            System.out.print("[" + cabina[fila][4] + "] ");
            System.out.print("[" + cabina[fila][5] + "] ");

            System.out.println();
        }
    }

    // =========================
    // TU PARTE (VENTA INDIVIDUAL + VIP)
    // =========================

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

        int[] pos = convertirAsiento(asiento);
        int fila = pos[0];
        int columna = pos[1];

        if (fila < 0 || fila >= 20 || columna < 0 || columna >= 6) {
            System.out.println("Asiento invalido.");
            return;
        }

        if (cabina[fila][columna].equals("X") || cabina[fila][columna].equals("B")) {
            System.out.println("Asiento no disponible.");
            return;
        }

        if (esVIP(fila)) {
            venderVIP(fila, columna);
        } else {
            cabina[fila][columna] = "X";
            ingresos += 50;
            System.out.println("Venta realizada. Total: $50");
        }
    }

    public static void venderVIP(int fila, int columna) {

        if (!cabina[fila][columna].equals("L")) {
            System.out.println("Asiento no disponible.");
            return;
        }

        if (fila > 0 && !cabina[fila - 1][columna].equals("L")) {
            System.out.println("No se puede vender por distanciamiento.");
            return;
        }

        if (fila < 19 && !cabina[fila + 1][columna].equals("L")) {
            System.out.println("No se puede vender por distanciamiento.");
            return;
        }

        cabina[fila][columna] = "X";

        if (fila > 0) cabina[fila - 1][columna] = "B";
        if (fila < 19) cabina[fila + 1][columna] = "B";

        ingresos += 150;

        System.out.println("Venta VIP realizada. Total: $150");
    }

    // =========================
    // PARTE DE TU COMPAÑERO
    // =========================

    public static void buscarContiguos() {

        boolean encontrado = false;

        for (int fila = 0; fila < 20 && !encontrado; fila++) {

            if (cabina[fila][0].equals("L") && cabina[fila][1].equals("L")) {
                System.out.println("A" + (fila + 1) + " y B" + (fila + 1));
                encontrado = true;
            } else if (cabina[fila][1].equals("L") && cabina[fila][2].equals("L")) {
                System.out.println("B" + (fila + 1) + " y C" + (fila + 1));
                encontrado = true;
            } else if (cabina[fila][3].equals("L") && cabina[fila][4].equals("L")) {
                System.out.println("D" + (fila + 1) + " y E" + (fila + 1));
                encontrado = true;
            } else if (cabina[fila][4].equals("L") && cabina[fila][5].equals("L")) {
                System.out.println("E" + (fila + 1) + " y F" + (fila + 1));
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No hay contiguos.");
        }
    }

    public static void asignacionAutomatica() {

        int opcion;
        int inicioFila, finFila, precio;

        System.out.println("1. Primera Clase ($150)");
        System.out.println("2. Económica ($50)");
        opcion = sc.nextInt();

        if (opcion == 1) {
            inicioFila = 0;
            finFila = 4;
            precio = 150;
        } else {
            inicioFila = 5;
            finFila = 19;
            precio = 50;
        }

        for (int f = inicioFila; f <= finFila; f++) {
            for (int c = 0; c < 6; c++) {

                if (cabina[f][c].equals("L")) {
                    cabina[f][c] = "X";
                    ingresos += precio;

                    System.out.println("Asignado: " + (char)('A' + c) + (f + 1));
                    return;
                }
            }
        }

        System.out.println("No hay disponibilidad.");
    }

    public static void reporte() {

        int libres = 0, ocupados = 0, bloqueados = 0;
        int izq = 0, der = 0;

        for (int f = 0; f < 20; f++) {
            for (int c = 0; c < 6; c++) {

                if (cabina[f][c].equals("L")) libres++;
                else if (cabina[f][c].equals("X")) {
                    ocupados++;
                    if (c < 3) izq++;
                    else der++;
                } else if (cabina[f][c].equals("B")) {
                    bloqueados++;
                }
            }
        }

        System.out.println("\nREPORTE");
        System.out.println("Libres: " + libres);
        System.out.println("Ocupados: " + ocupados);
        System.out.println("Bloqueados: " + bloqueados);
        System.out.println("Ingresos: $" + ingresos);
    }

    // =========================
    // MENU
    // =========================

    public static void menuPrincipal() {

        int opcion;

        do {
            System.out.println("\n===== AERO-USAC =====");
            System.out.println("1. Venta Individual");
            System.out.println("2. Buscar Contiguos");
            System.out.println("3. Asignacion Automatica");
            System.out.println("4. Mostrar Cabina");
            System.out.println("5. Reporte");
            System.out.println("6. Salir");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    venderAsiento();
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