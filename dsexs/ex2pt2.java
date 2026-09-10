import java.util.ArrayList;
import java.util.Scanner;

public class Controle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Aluno> alunos = new ArrayList<>();

        while (true) {

            System.out.print("Digite o nome do aluno (ou 'fim' para encerrar): ");
            String nome = sc.nextLine();

            if (nome.equalsIgnoreCase("fim")) {
                break;
            }

            System.out.print("Digite a primeira nota (0 a 100): ");
            int nota1 = sc.nextInt();

            System.out.print("Digite a segunda nota (0 a 100): ");
            int nota2 = sc.nextInt();

            sc.nextLine();

            Aluno aluno = new Aluno(nome, nota1, nota2);
            alunos.add(aluno);

            System.out.println("Aluno cadastrado!\n");
        }

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno foi cadastrado.");
            sc.close();
            return;
        }

        // Calcula a média da turma
        double soma = 0;

        for (Aluno aluno : alunos) {
            soma += aluno.calcularMedia();
        }

        double mediaTurma = soma / alunos.size();

        int aprovados = 0;
        int finalistas = 0;
        int reprovados = 0;

        // Conta aprovados, finalistas e reprovados
        for (Aluno aluno : alunos) {

            double media = aluno.calcularMedia();

            if (media >= 60) {
                aprovados++;
            } else if (media >= 40) {
                finalistas++;
            } else {
                reprovados++;
            }
        }

        System.out.println("\n===== RESULTADO =====");
        System.out.printf("Média da turma: %.2f%n", mediaTurma);
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Finalistas: " + finalistas);
        System.out.println("Reprovados: " + reprovados);

        // Alunos abaixo da média da turma
        System.out.println("\nAlunos abaixo da média da turma:");

        for (int i = 0; i < alunos.size(); i++) {

            Aluno aluno = alunos.get(i);

            if (aluno.calcularMedia() < mediaTurma) {
                System.out.println(
                    "Código: " + i +
                    " | Nome: " + aluno.getNome() +
                    " | Média: " + aluno.calcularMedia()
                );
            }
        }

        sc.close();
    }
}