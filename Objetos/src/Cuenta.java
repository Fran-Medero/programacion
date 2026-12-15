import java.util.Scanner;

public class Cuenta {

    static double saldo;
    static double retirar;
    static double ingresar;
    static int contadorReintegro = 0;
    static int contadorIngresado = 0;


    // Contructor:
    public Cuenta(double saldo) {
        this.saldo = saldo;
        this.retirar = 0;
        this.ingresar = 0;
    }

    public static void setSaldo(double saldo) {
        Cuenta.saldo = saldo;
    }
    public static double getSaldo() {
        return saldo;
    }

    public static void setIngresar(double ingresar) {
        Cuenta.ingresar = ingresar;
    }
    public static double getIngresar() {
        return ingresar;
    }

    public static void setRetirar(double retirar) {
        Cuenta.retirar = retirar;
    }
    public static double getRetirar() {
        return retirar;
    }

    public static double retirarDinero(double retirar) {
        double dineroRetirado;
        dineroRetirado = saldo - retirar;
        saldo = dineroRetirado;
        contadorReintegro++;
        return saldo;
    }
    public static double ingresarDinero(double ingresar) {
        double dineroIngresado;
        dineroIngresado = saldo + ingresar;
        saldo = dineroIngresado;
        contadorIngresado++;
        return saldo;
    }


    static void main(String[] args) {
        Scanner tec = new Scanner(System.in);
        Cuenta saldo = new Cuenta(1000);
        boolean entrarAlSwitch = true;

        do {
            System.out.println("Que quieres hacer?");
            System.out.println("1.Hacer un reintegro, 2. Hacer un ingreso, 3. Consultar el saldo y el número de reintegros e ingresos realizados. O 4. Salir ");
            int menu = tec.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Cuanto dinero quieres retira?");
                    double retirar = tec.nextDouble();
                    System.out.println(retirarDinero(retirar));
                    break;

                case 2:
                    System.out.println("Cuanto dinero quieres ingresar?");
                    double ingresar = tec.nextDouble();
                    System.out.println(ingresarDinero(ingresar));
                    break;

                case 3:
                    System.out.println("Este es el saldo disponible : " + getSaldo());
                    System.out.println("Este es el numero de reintegros realizados : " + contadorReintegro);
                    System.out.println("Este es el numero de ingresos realizados : " + contadorIngresado);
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
