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

    public boolean servirCafe(double dineroCliente) {
        if (cambioCafe(dineroCliente)) {
            double cambio = monedero - dineroCliente;
            System.out.println("Reocoge su cambio: " + cambio + " euros");
            return true;
        } else {
            System.out.println("No disponemos de cambio ahora mismo, Lo siento. :( o el dinero que has introducido no es valido");
            return false;
        }
    }

    public boolean cambioCafe(double dineroCliente) {
        if (monedero < dineroCliente || dineroCliente < 1) {
            return false;
        } else {
            return true;
        }
    }

    public boolean servirLeche(double dineroCliente2) {
        if (cambioLeche(dineroCliente2)) {
            double cambio = monedero - dineroCliente2;
            System.out.println("Reocoge su cambio: " + cambio + " euros");
            return true;
        } else {
            System.out.println("No disponemos de cambio ahora mismo, Lo siento. :( o el dinero que has introducido no es valido");
            return false;
        }
    }

    public boolean cambioLeche(double dineroCliente2) {
        if (monedero < dineroCliente2 || dineroCliente2 < 1) {
            return false;
        } else {
            return true;
        }
    }

    public boolean servirCafeLeche(double dineroCafeLeche) {
        if (cambioCafeLeche(dineroCafeLeche)) {
            double cambio = monedero - dineroCafeLeche;
            System.out.println("Reocoge su cambio: " + cambio + " euros");
            return true;
        } else {
            System.out.println("No disponemos de cambio ahora mismo, Lo siento. :( o el dinero que has introducido no es valido");
            return false;
        }
    }

    public boolean cambioCafeLeche(double dineroCafeLeche) {
        if (monedero < dineroCafeLeche || dineroCafeLeche < 1) {
            return false;
        } else {
            return true;
        }
    }

    /**
     *
     *  Este metodo creara las opciones del menu
     */
     public void menuPrincipal() {
        boolean apagarMaquina = false;
        do {
            System.out.println("Este es el menu:");
            int opciones = MiEntradaSalida.leerEntero("Pulse 1. Para servir café solo (1 euro) " +
                    " Pulse 2. Para servir leche (0,8 euros) " +
                    " Pulse 3. Para servir café con leche (1,5 euros) " +
                    " Pulse 4. Para consultar estado máquina. Aparecen los datos de los depósitos y del monedero " +
                    " Pulse 5. Para apagar la máquina y salir ");
            switch (opciones) {
                case 1:
                    int dineroCliente = MiEntradaSalida.leerEntero(" Introduzca el dinero que vas a pagar: ");
                    if (servirCafe(dineroCliente)) {
                        System.out.println("Producto servido");
                    }
                    break;

                case 2:
                    int dineroLeche = MiEntradaSalida.leerEntero(" Introduzca el dinero que vas a pagar: ");
                    if (servirLeche(dineroLeche)) {
                        System.out.println("Producto servido");
                    }
                    break;

                case 3:
                    int dineroCafeLeche = MiEntradaSalida.leerEntero(" Introduzca el dinero que vas a pagar: ");
                    if (servirCafeLeche(dineroCafeLeche)) {
                        System.out.println("Producto servido");
                    }
                    break;
            }
        }while (!apagarMaquina);
    }
}
