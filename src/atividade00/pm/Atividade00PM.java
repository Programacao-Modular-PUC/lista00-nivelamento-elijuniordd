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

        double[] temp = new double[12];
        String[] meses = {"Janeiro","Fevereiro","Março","Abril","Maio","Junho",
                "Julho","Agosto","Setembro","Outubro","Novembro","Dezembro"};

        for (int i = 0; i < 12; i++) {
            System.out.print("Temperatura de " + meses[i] + ": ");
            temp[i] = sc.nextDouble();
        }

        double maior = temp[0];
        double menor = temp[0];
        int mesMaior = 0;
        int mesMenor = 0;

        for (int i = 1; i < 12; i++) {

            if (temp[i] > maior) {
                maior = temp[i];
                mesMaior = i;
            }

            if (temp[i] < menor) {
                menor = temp[i];
                mesMenor = i;
            }
        }

        System.out.println("Maior temperatura: " + maior + " em " + meses[mesMaior]);
        System.out.println("Menor temperatura: " + menor + " em " + meses[mesMenor]);

        sc.close();
    }
}

