package Matrices;

public class Ejercicio16 {
     static void main(String[] args) {
        int[][] matriz = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 0},
                {3, 2, 1, 4, 5},
                {9, 5, 8, 6, 7},
                {0, 9, 8, 5, 4}
        };

        int[][] matrizContador = sacarColindantesPares(matriz);

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println(" ");

        for (int i = 0; i < matrizContador.length; i++) {
            for (int j = 0; j < matrizContador[i].length; j++) {
                System.out.print(matrizContador[i][j] + " ");
            }
            System.out.println();
        }
    }

    /**
     * Recorrer las casillas que tiene alrededor, y contar las pares
     * @param matriz Usamos la matrix creada en el main
     * @return te devuelve el contador de la matriz
     */

    public static int[][] sacarColindantesPares(int[][] matriz) {

        int[][] matrizContador = new int[matriz.length][matriz[0].length];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                int contador = 0;

                for (int k = i - 1; k <= i + 1; k++) {
                    for (int l = j - 1; l <= j + 1; l++) {
                        // Saltar la propia casilla
                        if (k == i && l == j) {
                            continue;
                        }
                        // Comprobar que la posición existe
                        if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[k].length) {
                            if (matriz[k][l] % 2 == 0) {
                                contador++;
                            }
                        }
                    }
                }

                matrizContador[i][j] = contador;
            }
        }

        return matrizContador;
    }


}