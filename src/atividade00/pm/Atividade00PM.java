/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade00.pm;

import java.util.Scanner;

/**
 *
 * @author glbra
 */
public class Atividade00PM {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Digite três númros inteiros:");

        Scanner sc = new Scanner(System.in);
        int[] num = new int[3];
        for(int i = 0; i <= 2;i++)
        {
            num[i] = sc.nextInt();
        }

        int x = num[0];
        int y = num[1];
        int z = num[2];

        int maior = num[0];
        int menor = num[0];
        for (int i = 1; i < 3; i++) {
            if (num[i] > maior) {
                maior = num[i];
            }
            if (num[i] < menor) {
                menor = num[i];
            }
        }
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        int inicio = y;
        int fim = z;

        if (y > z) {
            inicio = z;
            fim = y;
        }

        if (x >= inicio && x <= fim) {
            System.out.println("x está dentro do intervalo [" + inicio + ", " + fim + "]");
        } else {
            System.out.println("x está fora do intervalo [" + inicio + ", " + fim + "]");
        }

        if (y != 0 && z != 0 && x % y == 0 && x % z == 0) {
            System.out.println("x é divisível por y e por z");
        } else {
            System.out.println("x NÃO é divisível por y e por z");
        }

        sc.close();
    }
}
