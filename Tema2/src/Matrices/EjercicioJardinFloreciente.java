package Matrices;

public class EjercicioJardinFloreciente {
    // Constantes:
    static final int FLOR = 1;
    static final int AGUA = 2;
    static final int ABEJA = 5;
    static final int MALAHIERBA = 3;
    static final int GUSANO = 4;

    // Booleanos
    static boolean agua = false;
    static boolean abeja = false;
    static boolean malaHierba = false;
    static boolean hayGusano = false;

    public static void main(String[] args) {
        boolean florece = false;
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

        for (int i = 0; i < jardin.length; i++) {
            for (int j = 0; j < jardin[i].length; j++) {
                if (jardin[i][j] != FLOR) {
                    continue;
                }
                if (hayAbeja(jardin, i, j) && hayAgua(jardin, i, j) && (!hayMalaHierba(jardin, i, j) || hayGusano(jardin, i, j))) {
                    florece = true;
                }



                if (florece) {
                    System.out.println("La flor de la posicion " + i + "," + j + " florecera");
                    florece = false;
                }
            }
        }
    }


    static public boolean hayAgua(int[][] matriz, int i, int j) {
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                // Comprobar que la posición existe
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == AGUA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static public boolean hayAbeja(int[][] matriz, int i, int j) {
        for (int k = i - 3; k <= i + 3; k++) {
            for (int l = j - 3; l <= j + 3; l++) {
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == ABEJA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static public boolean hayMalaHierba(int[][] matriz, int i, int j) {
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == MALAHIERBA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static public boolean hayGusano(int[][] matriz, int i, int j){
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == GUSANO) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
