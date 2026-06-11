import com.orientacaoobjetos.entity.Aluno;

import java.util.Scanner;

public class GerenciamentoDeAlunos {
    public static void main(String[] args) throws Exception {

        //criar um objeto alunos com atributos e metodos
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a quantidade de alunos");
        Aluno[] aluno = new Aluno[scanner.nextInt()];
        for (int i = 0; i < aluno.length; i++) {
            System.out.println("Informe o nome");
            scanner.nextLine();
            String nome = scanner.nextLine();
            System.out.println("Informe a idade");
            int idade = scanner.nextInt();
            aluno[i] = new Aluno(nome,idade);
            System.out.println(" Digite quantas provas o aluno realisou");
            aluno[i].setQuantidadeProvas(scanner.nextInt());

            aluno[i].addNota();


        }
        mostrarAlunos(aluno);

    }
    private static void mostrarAlunos(Aluno [] alunos){
        System.out.println("__Dados dos alunos__");
        System.out.println("--------------------");
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i]);

        }
    }
}

