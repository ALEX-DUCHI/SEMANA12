/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;

/**
 *
 * @author User
 */
public class Programa1_busqueda2D {

     public static void main(String[] args) {
        int[][] matriz = {
            {1, 5, 8},
            {3, 7, 9},
            {4, 2, 6}
        };
        int valorABuscar = 2;
        int[] resultado = buscarValor(matriz, valorABuscar);
        if (resultado[0] != -1) {
            System.out.println("Valor encontrado en la posicion: Fila = " + resultado[0] + ", Columna = " + resultado[1]);
        } else {
            System.out.println("Valor no encontrado en la matriz.");
        }
    }
    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {-1, -1};
    }
}