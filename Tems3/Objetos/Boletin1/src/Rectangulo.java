public class Rectangulo {

    //Crear una clase Rectangulo con los atributos longitud y ancho, cada uno con un
    //valor predeterminado igual a 1. Proporcionar los métodos set y get para los
    //atributos longitud y ancho respectivamente. El metodo set debe verificar que
    //longitud y ancho contengan números reales mayores que cero y menores que
    //20. Además, proporcionar métodos que calculen el perímetro y el área del
    //rectángulo.
    //Escribir un metodo main que solicite los datos de un rectángulo y muestre cual es
    //su área y su perímetro. Probar a introducir un dato incorrecto (mayor o igual que
    //20).

    private int longitud;
    private int ancho;


    // Constructor por defecto si no lo inicializo.
    public Rectangulo() {
        this.longitud = 1;
        this.ancho = 1;
    }

    // Constructor si le doy algún tamaño.
    public Rectangulo(int longitud, int ancho) {
        this.longitud = longitud;
        this.ancho = ancho;
    }

    public void setAncho(int ancho) {
        if (ancho > 0 && ancho < 20) {
            this.ancho = 1;
        }
    }
    public int getAncho() {
        return ancho;
    }


    public void setLongitud(int longitud) {
        if (longitud > 0 && longitud < 20) {
            this.longitud = 1;
        }
    }
    public int getLongitud() {
        return longitud;
    }

    public int calcularPerimetro() {
        int resultado = 0;
        resultado = (longitud + ancho) * 2;
        return resultado;
    }

    public int calcularArea() {
        int resultado = 0;
        resultado = longitud * ancho;
        return resultado;
    }

    static void main(String[] args) {
        Rectangulo rectanguloA = new Rectangulo(5, 8);
        System.out.println( "El perimetro es :" + rectanguloA.calcularPerimetro());
        System.out.println( "El area es :" + rectanguloA.calcularArea());
    }
}
