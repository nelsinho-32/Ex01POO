package poo;

public class Retangulo {
    private final double comprimento = 10;
    private final double largura = 5;

    public double calcularArea() {
        double area = comprimento * largura;
        return area;
    }

    public double calcularPerimetro() {
        double perimetro = (2 * comprimento) + (2 * largura);
        return perimetro;
    }

    public void imprimir() {
        System.out.println("Retangulo:");
        System.out.println("Comprimento: " + comprimento);
        System.out.println("Largura: " + largura);
        System.out.println("Area: " + calcularArea());
        System.out.println("Perimetro: " + calcularPerimetro());
    }
}
