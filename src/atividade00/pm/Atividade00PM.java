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
        System.out.println("Digite um número inteiro:");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fat = 1;
        for(int i = 1; i <= n; i++)
        {
            fat *= i;
        }
        System.out.println("O fatorial de " + n + " é: " + fat);

        sc.close();
    }

    
}
