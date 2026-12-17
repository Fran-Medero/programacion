package MaquinaCafe;

import utils.MiEntradaSalida;

public class Maquina {
    public static final int MAX_VALUE_CAFE = 50;
    public static final int MAX_VALUE_LECHE = 50;
    public static final int MAX_VALUE_VASOS = 80;

    public static final double PRECIO_CAFE = 1;
    public static final double PRECIO_LECHE = 0.8;
    public static final double PRECIO_VASOS = 1.5;

    private int cafe;
    private int leche;
    private int vasos;
    private double monedero;

    /**
     * Constructor que asigna un saldo por defecto.
     */
    public Maquina() {
        this.monedero = 20;
    }

    /**
     * Constructor que asigna el saldo de la máquina.
     * @param monedero dinero con el que inicializa la máquina.
     */
    public Maquina(double monedero) {

    }
    public int getVasos() {
        return vasos;
    }

    public double getMonedero() {
        return monedero;
    }

    public int getCafe() {
        return cafe;
    }

    public int getLeche() {
        return leche;
    }
}
