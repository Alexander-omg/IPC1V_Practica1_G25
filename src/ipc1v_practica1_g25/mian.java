/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipc1v_practica1_g25;

import java.util.Scanner;

public class IPC1V_Practica1_G25 {

    static String[][] cabina = new String[20][6];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        inicializarCabina();

    }

    public static void inicializarCabina() {

        for(int fila = 0; fila < 20; fila++) {

            for(int columna = 0; columna < 6; columna++) {

                cabina[fila][columna] = "L";

            }

        }

    }


}
