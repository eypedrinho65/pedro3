package org.example;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int[][] matriz = new int[3][3];
        int valor = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = valor++;
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(matriz[i][i]+ "\t");
            }
            System.out.println();
        }
    }
}