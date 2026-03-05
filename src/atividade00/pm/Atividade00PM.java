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

        int[] vetor = new int[6];

        for (int i = 0; i < 6; i++) {
            System.out.print("Digite um número: ");
            vetor[i] = sc.nextInt();
        }

        int somaPares = 0;
        int qtdImpares = 0;

        System.out.println("RELATÓRIO");

        System.out.println("Números pares:");

        for (int i = 0; i < 6; i++) {

            if (vetor[i] % 2 == 0) {
                System.out.println("Número " + vetor[i] + " na posição " + (i+1));
                somaPares += vetor[i];
            }
        }

        System.out.println("Soma dos pares = " + somaPares);

        System.out.println("Números ímpares:");

        for (int i = 0; i < 6; i++) {

            if (vetor[i] % 2 != 0) {
                System.out.println("Número " + vetor[i] + " na posição " + (i+1));
                qtdImpares++;
            }
        }

        System.out.println("Quantidade de ímpares = " + qtdImpares);

        sc.close();
    }
}

