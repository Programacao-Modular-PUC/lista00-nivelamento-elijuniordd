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

        double[][] vendas = new double[12][4];

        String[] meses = {"Janeiro","Fevereiro","Março","Abril","Maio","Junho",
                "Julho","Agosto","Setembro","Outubro","Novembro","Dezembro"};

        for (int i = 0; i < 12; i++) {

            for (int j = 0; j < 4; j++) {

                System.out.print("Venda do mês " + meses[i] + " semana " + (j+1) + ": ");
                vendas[i][j] = sc.nextDouble();
            }
        }

        double totalAno = 0;

        System.out.println("\nTotal por mês:");

        for (int i = 0; i < 12; i++) {

            double somaMes = 0;

            for (int j = 0; j < 4; j++) {
                somaMes += vendas[i][j];
            }

            System.out.println(meses[i] + ": " + somaMes);

            totalAno += somaMes;
        }

        System.out.println("\nTotal por semana:");

        for (int j = 0; j < 4; j++) {

            double somaSemana = 0;

            for (int i = 0; i < 12; i++) {
                somaSemana += vendas[i][j];
            }

            System.out.println("Semana " + (j+1) + ": " + somaSemana);
        }

        System.out.println("\nTotal vendido no ano: " + totalAno);

        sc.close();
    }
}

