package poo;

public class DVD {
    private  String titulo;
    private  Double aluguelDia;

    public DVD(String titulo, double aluguelDia) {
        this.titulo = titulo;
        this.aluguelDia = aluguelDia;
    }

    public Double calcularAluguel(int dias) {
        Double total = aluguelDia * dias;
        return total;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getAluguelDia() {
        return aluguelDia;
    }

    public void setAluguelDia(Double aluguelDia) {
        this.aluguelDia = aluguelDia;
    }

    @Override
    public String toString() {
        
        return "Fita: " + titulo + " | Valor do aluguel por dia: R$ " + aluguelDia;
    }
}
