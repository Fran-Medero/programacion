package cuentaCorriente;

import java.util.Scanner;

public class Cuenta {

    //Realizar un programa que permita gestionar el saldo de una cuenta corriente. Una
    //vez introducido el saldo inicial, se mostrará un menú que permitirá efectuar las
    //siguientes operaciones:
    //1. Hacer un reintegro, se pedirá la cantidad a retirar.
    //2. Hacer un ingreso, se pedirá la cantidad a ingresar.
    //3. Consultar el saldo y el número de reintegros e ingresos
    //realizados.
    //4. Finalizar las operaciones. Debe confirmar si realmente desea
    //salir e informar del saldo al final de todas las operaciones.
    //Debe realizarse una clase cuentaCorriente.Cuenta y la clase Principal.+-

    private double saldo;
    private double retirar;
    private double ingresar;
    private int contadorReintegro = 0;
    private int contadorIngresado = 0;


    // Contructor:
    public Cuenta(double saldo) {
        this.saldo = saldo;
        retirar = 0;
        ingresar = 0;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public double getSaldo() {
        return saldo;
    }

    public void setIngresar(double ingresar) {
        this.ingresar = ingresar;
    }
    public double getIngresar() {
        return ingresar;
    }

    public void setRetirar(double retirar) {
        this.retirar = retirar;
    }
    public double getRetirar() {
        return retirar;
    }

    public double retirarDinero(double retirar) {
        double dineroRetirado;
        if (saldo > retirar && retirar > 0) {
            dineroRetirado = saldo - retirar;
            saldo = dineroRetirado;
            contadorReintegro++;
        } else {
            System.out.println("No hay suficiente dinero");
        }
        return saldo;
    }
    public double ingresarDinero(double ingresar) throws CuentaException {
        double dineroIngresado;

        if (ingresar > 0) {
            dineroIngresado = saldo + ingresar;
            saldo = dineroIngresado;
            contadorIngresado++;
        } else {
            throw new CuentaException("La cantidad no es válida");
        }
        return saldo;
    }


     static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        System.out.println("Cuanto dinero quieres tener en el Saldo Inicial :");
        Cuenta saldo = new Cuenta(tec.nextInt());
        System.out.println("Ahora tienes en la cuenta : " + saldo.getSaldo());
        boolean entrarAlSwitch = true;

         do {
             System.out.println("Que quieres hacer?");
             System.out.println("1. Hacer un reintegro");
             System.out.println("2. Hacer un ingreso");
             System.out.println("3. Consultar el saldo y el número de reintegros e ingresos realizados.");
             System.out.println("4. Salir");
             int menu = tec.nextInt();

             switch (menu) {
                 case 1:
                     System.out.println("Cuanto dinero quieres retira?");
                     double retirar = tec.nextDouble();
                     saldo.retirarDinero(retirar);
                     System.out.println("Ahora tienes : " + saldo.getSaldo());
                     break;

                 case 2:
                     System.out.println("Cuanto dinero quieres ingresar?");
                     double ingresar = tec.nextDouble();
                     try {
                         saldo.ingresarDinero(ingresar);
                     } catch (CuentaException e) {
                         System.out.println(e.getMessage());
                     }
                     System.out.println("Ahora tienes : " + saldo.getSaldo());
                     break;

                 case 3:
                     System.out.println("Este es el saldo disponible : " + saldo.getSaldo());
                     System.out.println("Este es el numero de reintegros realizados : " + saldo.contadorReintegro);
                     System.out.println("Este es el numero de ingresos realizados : " + saldo.contadorIngresado);
                     break;

                 case 4:
                     System.out.println("Hasta luego");
                     entrarAlSwitch = false;
                     break;

                 default:
                     System.out.println("No es correcto");
             }
         }while (entrarAlSwitch);
    }
}
