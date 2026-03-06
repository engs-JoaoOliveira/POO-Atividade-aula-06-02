package POO_Aula06.POO_Atividade_06_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno aluno = new Aluno();
        int escolha;
        do {
            System.out.println("Sistema de notas");
            System.out.println("1 - Adicionar nota");
            System.out.println("2 - Retirar nota");
            System.out.println("3 - Consultar nota");
            System.out.println("4 - Encerrar");
            escolha = sc.nextInt();
            if (escolha == 1) {
                System.out.print("Digite a nota para adicionar: ");
                double valor = sc.nextDouble();
                aluno.adicionarNota(valor);
            } 
            else if (escolha == 2) {
                System.out.print("Digite a nota para retirar: ");
                double valor = sc.nextDouble();
                aluno.tirarNota(valor);
            } 
            else if (escolha == 3) {
                aluno.verNota();
            }
        } while (escolha != 4);

        sc.close();
    }
}