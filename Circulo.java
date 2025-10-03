package poo;

public class Circulo {
    private double raio = 7;
    private double pi = 3.14;

    public double calcularArea() {
        double area = (pi * raio * raio);
        return area;
    }

    public double calcularPerimetro() {
        double perimetro = (2 * pi * raio);
        return perimetro;
    }

    public void imprimir() {
        System.out.println("Circulo:");
        System.out.println("Raio: " + raio);
        System.out.println("pi: " + pi);
        System.out.println("Area: " + calcularArea());
        System.out.println("Perimetro: " + calcularPerimetro());
    }
}
