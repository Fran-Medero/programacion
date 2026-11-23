package Matrices;

public class EjercicioJardinFloreciente {
    public static void main(String[] args) {
        int[][] jardin = {
                {1, 0, 0, 0, 1, 0, 0, 0, 2, 1, 1, 0, 0, 5, 0},
                {0, 2, 0, 5, 0, 0, 3, 0, 1, 0, 0, 0, 1, 0, 0},
                {3, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 2, 4},
                {0, 0, 2, 0, 0, 0, 0, 0, 2, 1, 3, 0, 0, 0, 1},
                {0, 0, 1, 0, 0, 0, 3, 0, 1, 0, 0, 0, 0, 0, 3},
                {4, 3, 0, 0, 0, 2, 1, 0, 0, 0, 0, 5, 0, 0, 0},
                {1, 2, 0, 5, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 2},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1},
                {3, 0, 0, 0, 0, 0, 2, 1, 4, 0, 0, 0, 1, 0, 0},
                {2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 3, 0},
                {0, 0, 5, 1, 0, 0, 0, 5, 0, 3, 0, 0, 1, 0, 0},
                {1, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 5, 2, 4, 0},
                {0, 0, 1, 3, 0, 0, 1, 0, 0, 1, 0, 0, 1, 3, 0},
                {0, 1, 2, 1, 0, 0, 0, 0, 0, 2, 3, 1, 0, 0, 1},
                {1, 3, 4, 0, 0, 5, 0, 0, 1, 0, 0, 0, 0, 4, 2}
        };
    }

    static public void recorreMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                boolean florece = hayAgua(matriz, i, j);
            }
        }
    }

    static public boolean hayAgua(int[][] matriz, int i, int j) {
        for (int k = i-1; k < i+1; k++) {
            for (int l = j-1; l < j+1; l++) {
                if (k != 2 || l != 2) {
                    return false;
                }
            }
        }
        return true;
    }

    static public boolean hayAbeja(int[][] matriz, int i, int j) {
        for (int k = i-3; k < i+3; k++) {
            for (int l = j-3; l < j+3; l++) {
                if (k != 5 || l != 5) {
                    return false;
                }
            }
        }
        return true;
    }

    static public boolean hayMalaHierba(int[][] matriz, int i, int j) {
        for (int k = i-1; k < i+1; k++) {
            for (int l = j-1; l < j+1; l++) {
                if (k == 3 || l == 3) {
                    return false;
                }
                if (k == 4 || l == 4) {
                    return true;
                }
            }
        }
        return true;
    }
}
