/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matrizes_en_java;

import java.util.Random;

public class Matrizes_en_java {

    // funcion llenar matriz
    public static int[][] llenarmatriz() {
        Random aleatorio = new Random();
        int[][] matriz = new int[5][5];
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                matriz1[j] = aleatorio.nextInt(50) + 1;
            }
        }
        return matriz;
    }

    // funcion calcular promedio
    public static double calcularpromedio(int[][] matriz) {
        double suma = 0;
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                suma = suma + matriz1[j];
            }
        }
        double promedio = suma / (matriz.length * matriz[0].length);
        return promedio;
    }

    // funcion hallar mayor
    public static int hallarmayor(int[][] matriz) {
        int mayor = matriz[0][0];
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                if (matriz1[j] > mayor) {
                    mayor = matriz1[j];
                }
            }
        }
        return mayor;
    }

    // funcion contar cuantas veces se repite un numero
    public static int contarrepeticiones(int[][] matriz, int numero) {
        int contador = 0;
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                if (matriz1[j] == numero) {
                    contador = contador + 1;
                }
            }
        }
        return contador;
    }

    // funcion es primo
    public static boolean esprimo(int numero) {
        boolean primo = true;
        if (numero < 2) {
            primo = false;
        }
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                primo = false;
            }
        }
        return primo;
    }

    // funcion sumar diagonal principal
    public static int sumardiagonalprincipal(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma = suma + matriz[i][i];
        }
        return suma;
    }

    // funcion sumar diagonal secundaria
    public static int sumardiagonalsecundaria(int[][] matriz) {
        int suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            suma = suma + matriz[i][matriz.length - 1 - i];
        }
        return suma;
    }

    // funcion sumar ultima fila
    public static int sumarultimafila(int[][] matriz) {
        int suma = 0;
        int ultima = matriz.length - 1;
        for (int j = 0; j < matriz[ultima].length; j++) {
            suma = suma + matriz[ultima][j];
        }
        return suma;
    }

    // funcion es cuadrado magico: todas las filas, columnas y diagonales suman igual
    public static boolean escuadradomagico(int[][] matriz) {
        boolean magico = true;
        int meta = sumardiagonalprincipal(matriz);
        if (sumardiagonalsecundaria(matriz) != meta) {
            magico = false;
        }
        for (int i = 0; i < matriz.length; i++) {
            int sumafila = 0;
            int sumacolumna = 0;
            for (int j = 0; j < matriz.length; j++) {
                sumafila = sumafila + matriz[i][j];
                sumacolumna = sumacolumna + matriz[j][i];
            }
            if (sumafila != meta || sumacolumna != meta) {
                magico = false;
            }
        }
        return magico;
    }

    public static void main(String[] args) {
        int[][] matriz = llenarmatriz();

        // para probar el cuadrado magico, comenta la linea de arriba y usa esta:
        // int[][] matriz = {{17, 24, 1, 8, 15}, {23, 5, 7, 14, 16}, {4, 6, 13, 20, 22}, {10, 12, 19, 21, 3}, {11, 18, 25, 2, 9}};

        System.out.println("la matriz es:");
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.print(matriz1[j] + "\t");
            }
            System.out.println();
        }

        System.out.println("el promedio es: " + calcularpromedio(matriz));

        int mayor = hallarmayor(matriz);
        int repeticiones = contarrepeticiones(matriz, mayor);
        System.out.println("el mayor es: " + mayor + " y se repite " + repeticiones + " veces");

        System.out.println("los numeros primos son:");
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                if (esprimo(matriz1[j])) {
                    System.out.println(matriz1[j]);
                }
            }
        }

        System.out.println("los numeros pares son:");
        for (int[] matriz1 : matriz) {
            for (int j = 0; j < matriz1.length; j++) {
                if (matriz1[j] % 2 == 0) {
                    System.out.println(matriz1[j]);
                }
            }
        }

        int principal = sumardiagonalprincipal(matriz);
        int secundaria = sumardiagonalsecundaria(matriz);
        System.out.println("suma de la diagonal principal: " + principal);
        System.out.println("suma de la diagonal secundaria: " + secundaria);
        System.out.println("suma de las dos diagonales: " + (principal + secundaria));

        System.out.println("suma de la ultima fila: " + sumarultimafila(matriz));

        if (escuadradomagico(matriz)) {
            System.out.println("Cuadrado Mágico");
        }
    }
}