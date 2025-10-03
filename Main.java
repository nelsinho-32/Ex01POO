package poo;

public class Main {
    public static void main(String[] args) {
        Quadrado x = new Quadrado(2.2);
        x.imprimir();

        imprimirLinha();
        Retangulo y = new Retangulo();
        y.imprimir();

        imprimirLinha();
        Circulo z = new Circulo();
        z.imprimir();

        imprimirLinha();
        DVD dvd = new DVD("O Poderoso Chefão", 4.5);
        DVD dvd2 = new DVD("Titanic", 2.5);
        DVD dvd3 = new DVD("Viagem ao centro da Terra", 7.5);
        System.out.println(dvd);
        System.out.println(dvd2);
        System.out.println(dvd3);

        imprimirLinha();
        Funcionario funcionario = new Funcionario(02, "Nelson", "123.456.789-00", "Rua Ramiro Alves", "83 9 9999-9999", 30, 100.00);
        System.out.println(funcionario);

        imprimirLinha();
        Calendario data = new Calendario(2, 2, 2005);
        data.mostrarData();
        data.anoBissexto();

        Calendario data2 = new Calendario(2, 7, 2024);
        data2.mostrarData();
        data2.anoBissexto();
    }

    public static void imprimirLinha() {
        System.out.println("--------------------------------------------------");
    }
}
