public class Funcionario {

    private String nome;
    private int datanascimento;
    private double salario;
    private boolean CltOuNao;

    public boolean isCltOuNao() {
        return CltOuNao;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public int getDatanascimento() {
        return datanascimento;
    }

    public Funcionario (String nome, int datanascimento, double salario,boolean CltouNao){

        this.CltOuNao = CltouNao;
        this.datanascimento = datanascimento;
        this.nome = nome;
        this.salario=salario;
    }

}
