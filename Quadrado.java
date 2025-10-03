package poo;

public class Quadrado {
    private double lado;

    public double calcularArea() {
        double area = lado * lado;
        return area;
    }

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public double calcularPerimetro() {
        double perimetro = 4 * lado;
        return perimetro;
    }

    public void imprimir() {
        System.out.println("Quadrado:");
        System.out.println("Lado: " + lado);
        System.out.println("Area: " + calcularArea());
        System.out.println("Perimetro: " + calcularPerimetro());
    }
}
