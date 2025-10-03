package poo;

public class Funcionario {
    private int codigo;
    private String nome;
    private String cpf;
    private String endereco;
    private String telefone;
    private int idade;
    private double salario;

    public Funcionario(int codigo, String nome, String cpf, String endereco, String telefone, int idade, double salario) {
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefone = telefone;
        this.idade = idade;
        this.salario = salario;
    }

    // @Data do lombok cria os getters e setters automaticamente
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double calculaSalarioLiquido() {
        double salarioFinal = this.salario - (this.salario * 0.11);
        return salarioFinal;
    }

    @Override
    public String toString() {
        return "Funcionario [ codigo = " + codigo + ", nome = " + nome + ", cpf = " + cpf + ", endereco = " + endereco
                + ", telefone = " + telefone + ", idade = " + idade + ", salario Bruto = " + salario + ", salario Final = " + calculaSalarioLiquido() + " ]";
    }
    
}
