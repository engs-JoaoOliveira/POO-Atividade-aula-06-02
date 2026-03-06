package POO_Aula06.POO_Atividade_06_02;
public class Aluno {

    private String nome;
    private double nota;
    public double getNota() {
        return nota;
    }
    public void adicionarNota(double valor) {
        if (valor > 0 && nota + valor <= 10) {
            nota += valor;
            System.out.println("Nota adicionada com sucesso.");
        } else {
            System.out.println("Valor inválido,  a nota não pode passar de 10 ou ser menor que 0.");
        }
    }
    public void tirarNota(double valor) {
        if (valor > 0 && nota >= valor) {
            nota -= valor;
            System.out.println("Nota retirada com sucesso.");
        } else {
            System.out.println("Não há nota suficiente para retirar.");
        }
    }
    public void verNota() {
        System.out.println("Nota atual: " + nota);
    }
}