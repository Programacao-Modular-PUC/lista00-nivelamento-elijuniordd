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

        int idade;
        int maiorIdade = 0;
        int menorIdade = 999;
        int contador = 0;

        while (true) {

            System.out.print("Digite a idade (-1 para parar): ");
            idade = sc.nextInt();

            if (idade == -1) {
                break;
            }

            System.out.print("Sexo (M/F): ");
            char sexo = sc.next().charAt(0);

            System.out.print("Cor dos olhos (A-azul V-verde C-castanho): ");
            char olhos = sc.next().charAt(0);

            System.out.print("Cor do cabelo (L-louro C-castanho P-preto): ");
            char cabelo = sc.next().charAt(0);

            if (idade > maiorIdade) {
                maiorIdade = idade;
            }

            if (idade < menorIdade) {
                menorIdade = idade;
            }

            if (sexo == 'F' && idade >= 18 && idade <= 35 && olhos == 'V' && cabelo == 'L') {
                contador++;
            }
        }

        System.out.println("Maior idade: " + maiorIdade);
        System.out.println("Menor idade: " + menorIdade);
        System.out.println("Quantidade de mulheres com essas características: " + contador);

        sc.close();
    }
}

