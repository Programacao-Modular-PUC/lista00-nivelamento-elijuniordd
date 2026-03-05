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

        double[] preco = new double[10];
        int[] quantidade = new int[10];

        double totalGeral = 0;

        for (int i = 0; i < 10; i++) {

            System.out.print("Preço do objeto " + (i+1) + ": ");
            preco[i] = sc.nextDouble();

            System.out.print("Quantidade vendida: ");
            quantidade[i] = sc.nextInt();
        }

        int maisVendido = 0;

        System.out.println("\nRELATÓRIO");

        for (int i = 0; i < 10; i++) {

            double total = preco[i] * quantidade[i];

            System.out.println("Objeto " + (i+1));
            System.out.println("Quantidade: " + quantidade[i]);
            System.out.println("Preço: " + preco[i]);
            System.out.println("Total: " + total);

            totalGeral += total;

            if (quantidade[i] > quantidade[maisVendido]) {
                maisVendido = i;
            }
        }

        double comissao = totalGeral * 0.05;
        double salario = 545 + comissao;

        System.out.println("Total das vendas: " + totalGeral);
        System.out.println("Comissão: " + comissao);
        System.out.println("Salário final: " + salario);

        System.out.println("Objeto mais vendido posição: " + (maisVendido+1));
        System.out.println("Valor: " + preco[maisVendido]);

        sc.close();
    }
}

