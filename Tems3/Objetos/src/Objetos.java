public class Objetos {
    // Atributos.
    private double longitud;
    private double ancho;


    // Crear constructor sin parametro.
    // El constructor solo se utiliza para crear objetos, no, para iniciarlos.
    public Objetos() {
        longitud = 1;
        ancho = 1;
    }

    public Objetos(double l, double a) {
        longitud = l;
        ancho = a;
    }

    // El set, solo se utiliza para modificar un atributo.
    public void setLongitud(double longitud) {
        // This es una referencia al propio objeto
        this.longitud = longitud;
    }

    static void main() {
        Objetos r = new Objetos();
        System.out.println(r);

        Objetos r2 = new Objetos(3, 4);
        System.out.println(r2);
    }
}
