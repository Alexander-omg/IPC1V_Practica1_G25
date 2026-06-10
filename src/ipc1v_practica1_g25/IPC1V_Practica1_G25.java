package ipc1v_practica1_g25;

import java.util.Scanner;

public class IPC1V_Practica1_G25 {
     //hola
    static String[][] cabina = new String[20][6];
    static int ingresos = 0;

    public static void main(String[] args) {

        inicializarCabina();
        menuPrincipal();

    }

    public static void inicializarCabina() {

        for (int fila = 0; fila < 20; fila++) {

            for (int columna = 0; columna < 6; columna++) {

                cabina[fila][columna] = "L";

            }

        }

    }
    //mostrar la cabina()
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
      //asientos continuos()
    public static void buscarContiguos() {

        boolean encontrado = false;

        for (int fila = 0; fila < 20 && !encontrado; fila++) {

            // A-B
            if (cabina[fila][0].equals("L") && cabina[fila][1].equals("L")) {

                System.out.println("Asientos contiguos encontrados: A"
                        + (fila + 1) + " y B" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }

            // B-C
            else if (cabina[fila][1].equals("L") && cabina[fila][2].equals("L")) {

                System.out.println("Asientos contiguos encontrados: B"
                        + (fila + 1) + " y C" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }

            // D-E
            else if (cabina[fila][3].equals("L") && cabina[fila][4].equals("L")) {

                System.out.println("Asientos contiguos encontrados: D"
                        + (fila + 1) + " y E" + (fila + 1));
                System.out.println("Total a pagar: $100");

                encontrado = true;
            }

            // E-F
            else if (cabina[fila][4].equals("L") && cabina[fila][5].equals("L")) {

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

    Scanner sc = new Scanner(System.in);

    int opcion;
    int inicioFila;
    int finFila;
    int precio;

    System.out.println("\n¿En qué clase desea buscar el asiento?");
    System.out.println("1. Primera Clase (Filas 1 a 5) - $150");
    System.out.println("2. Clase Económica (Filas 6 a 20) - $50");
    System.out.print("Seleccione: ");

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

    int ocupadosIzquierda = 0;
    int ocupadosDerecha = 0;

    for (int fila = 0; fila < 20; fila++) {

        for (int columna = 0; columna < 3; columna++) {

            if (cabina[fila][columna].equals("X")) {

                ocupadosIzquierda++;
            }
        }

        for (int columna = 3; columna < 6; columna++) {

            if (cabina[fila][columna].equals("X")) {

                ocupadosDerecha++;
            }
        }
    }

    int inicioColumna;
    int finColumna;

    if (ocupadosIzquierda < ocupadosDerecha) {

        inicioColumna = 0;
        finColumna = 2;

    } else if (ocupadosDerecha < ocupadosIzquierda) {

        inicioColumna = 3;
        finColumna = 5;

    } else {

        System.out.println("Ambos lados se encuentran balanceados.");

        inicioColumna = 0;
        finColumna = 5;
    }

    char[] letras = {'A', 'B', 'C', 'D', 'E', 'F'};

    boolean encontrado = false;

    for (int fila = inicioFila; fila <= finFila && !encontrado; fila++) {

        for (int columna = inicioColumna;
             columna <= finColumna && !encontrado;
             columna++) {

            if (cabina[fila][columna].equals("L")) {

                cabina[fila][columna] = "X";

                ingresos += precio;

                System.out.println(
                        "Para mantener el balance del vuelo, "
                        + "se le ha asignado el asiento "
                        + letras[columna] + (fila + 1));

                System.out.println(
                        "Total a pagar: $" + precio);

                encontrado = true;
            }
        }
    }

    if (!encontrado) {

        System.out.println(
                "No hay asientos disponibles en la clase seleccionada.");
    }
}
    //reporte del vuelo
    public static void reporte() {

    int libres = 0;
    int ocupados = 0;
    int bloqueados = 0;

    int izquierdo = 0;
    int derecho = 0;

    for (int fila = 0; fila < 20; fila++) {

        for (int columna = 0; columna < 6; columna++) {

            if (cabina[fila][columna].equals("L")) {

                libres++;

            } else if (cabina[fila][columna].equals("X")) {

                ocupados++;

                if (columna <= 2) {
                    izquierdo++;
                } else {
                    derecho++;
                }

            } else if (cabina[fila][columna].equals("B")) {

                bloqueados++;
            }
        }
    }

    double porcentajeIzquierdo = (izquierdo * 100.0) / 60;
    double porcentajeDerecho = (derecho * 100.0) / 60;

    System.out.println("\n===== REPORTE DEL VUELO =====");

    System.out.println("Asientos libres: " + libres);
    System.out.println("Asientos ocupados: " + ocupados);
    System.out.println("Asientos bloqueados: " + bloqueados);

    System.out.println("Ingresos recaudados: $" + ingresos);

    System.out.printf("Ocupacion lado izquierdo: %.2f%%\n",
            porcentajeIzquierdo);

    System.out.printf("Ocupacion lado derecho: %.2f%%\n",
            porcentajeDerecho);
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