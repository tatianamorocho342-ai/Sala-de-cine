/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication12;
import java.util.Scanner;
/**
 *
 * @author SUPER USUARIO
 */
public class JavaApplication12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] asientos = new int[3][4];
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("--- Bienvenido a la reserva de cine ---");
            System.out.print("Ingrese fila (0 a 2): ");
            int f = sc.nextInt();
            System.out.print("Ingrese columna (0 a 3): ");
            int c = sc.nextInt();
            if (f >= 0 && f < 3 && c >= 0 && c < 4) {asientos[f][c] = 1;
            System.out.println("\nAsiento [" + f + "][" + c + "] reservado con éxito.\n");
            } else {
                System.out.println("\nError: Posición fuera de rango.");
            }
            System.out.println("Estado de la sala:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
            
        }
   
