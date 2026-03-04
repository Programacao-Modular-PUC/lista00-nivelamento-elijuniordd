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
        Scanner teclado = new Scanner(System.in);

        System.out.println("Quantos alunos tem em cada turma?");
        int n = teclado.nextInt();

        // Criando os dois vetores com o tamanho que o usuario digitou
        int[] vetProg = new int[n];
        int[] vetMod = new int[n];

        // Lendo as matriculas da primeira turma
        System.out.println("Digite as matriculas de Programacao:");
        for (int i = 0; i < n; i++) {
            vetProg[i] = teclado.nextInt();
        }

        // Lendo as matriculas da segunda turma
        System.out.println("Digite as matriculas de Modelagem:");
        for (int i = 0; i < n; i++) {
            vetMod[i] = teclado.nextInt();
        }

        System.out.println("Alunos que estao nas duas turmas:");

        // Agora eu comparo cada um do primeiro vetor com todos do segundo
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (vetProg[i] == vetMod[j]) {
                    System.out.println("Matricula: " + vetProg[i]);
                }
            }
        }

        teclado.close();
    }
}

