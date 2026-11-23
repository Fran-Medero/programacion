package Matrices;

public class EjercicioJardinFloreciente {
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
                if (jardin[i][j] == 0) {
                    continue;
                }

                if (jardin[i][j] == 1) {
                    if (hayMalaHierba(jardin, i, j)) {
                        if (hayGusano(jardin, i, j)) {
                            if (hayAgua(jardin, i, j)) {
                                if (hayAbeja(jardin, i, j)) {
                                    florece = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        if (hayAgua(jardin, i, j)) {
                            if (hayAbeja(jardin, i, j)) {
                                florece = true;
                            }
                        }
                    }
                }
                if (florece) {
                    System.out.printf("La flor de la posicion %d,%d florecera%n", i, j);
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
                    if (matriz[k][l] == 2) {
                        agua = true;
                    }
                }
            }
        }
        return agua;
    }

    static public boolean hayAbeja(int[][] matriz, int i, int j) {
        for (int k = i - 3; k <= i + 3; k++) {
            for (int l = j - 3; l <= j + 3; l++) {
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == 5) {
                        abeja = true;
                    }
                }
            }
        }
        return abeja;
    }

    static public boolean hayMalaHierba(int[][] matriz, int i, int j) {
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == 3) {
                        malaHierba = true;
                    }
                }
            }
        }
        return malaHierba;
    }

    static public boolean hayGusano(int[][] matriz, int i, int j){
        for (int k = i - 1; k <= i + 1; k++) {
            for (int l = j - 1; l <= j + 1; l++) {
                if (k >= 0 && k < matriz.length && l >= 0 && l < matriz[0].length) {
                    if (matriz[k][l] == 4) {
                        hayGusano = true;
                    }
                }
            }
        }
        return hayGusano;
    }
}
