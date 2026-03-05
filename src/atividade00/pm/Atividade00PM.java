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
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tamanho do vetor X: ");
        int n = sc.nextInt();

        System.out.print("Digite o tamanho do vetor Y: ");
        int m = sc.nextInt();

        int[] X = new int[n];
        int[] Y = new int[m];
        int[] Z = new int[n + m]; // tamanho máximo possível

        int tamanhoZ = 0;

        // Ler vetor X
        System.out.println("Digite os elementos do vetor X:");
        for (int i = 0; i < n; i++) {
            X[i] = sc.nextInt();
            Z[tamanhoZ] = X[i];
            tamanhoZ++;
        }

        // Ler vetor Y
        System.out.println("Digite os elementos do vetor Y:");
        for (int i = 0; i < m; i++) {
            Y[i] = sc.nextInt();
        }

        // Verificar elementos de Y
        for (int i = 0; i < m; i++) {
            boolean existe = false;

            for (int j = 0; j < tamanhoZ; j++) {
                if (Y[i] == Z[j]) {
                    existe = true;
                }
            }

            if (!existe) {
                Z[tamanhoZ] = Y[i];
                tamanhoZ++;
            }
        }

        System.out.println("Vetor união Z:");
        for (int i = 0; i < tamanhoZ; i++) {
            System.out.print(Z[i] + " ");
        }

        sc.close();
    }
}

