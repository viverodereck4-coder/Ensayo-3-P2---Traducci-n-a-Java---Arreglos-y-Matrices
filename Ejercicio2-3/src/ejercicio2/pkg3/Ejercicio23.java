/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2.pkg3;

import java.util.Scanner;

/**
 *
 * @author Dereck Vivero
 */
public class Ejercicio23 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];
        int mayor, menor;
        int posMayor = 0;
        int posMenor = 0;

        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese el número para la posición " + i + ": ");
            numeros[i] = sc.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];

        for (int i = 1; i < 15; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posMenor = i;
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        System.out.println("Posición del mayor: " + posMayor);
        System.out.println("Posición del menor: " + posMenor);
    }
}
