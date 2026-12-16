package MaquinaCafe;

import utils.MiEntradaSalida;

public class Maquina {

    private int cafe;
    private int leche;
    private int vasos;
    private double monedero;

    //Creamos el constructor.
    public Maquina() {
        cafe = 50;
        leche = 50;
        vasos = 80;
        monedero = 0;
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
