import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Adicionar nota");
            System.out.println("2 - Remover nota");
            System.out.println("3 - Listar notas");
            System.out.println("4 - Calcular média");
            System.out.println("5 - Ordenar notas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite a nota: ");
                    double nota = sc.nextDouble();
                    notas.add(nota);
                    System.out.println("Nota adicionada!");
                    break;

                case 2:
                    if (notas.isEmpty()) {
                        System.out.println("Não existem notas cadastradas.");
                    } else {
                        System.out.println("\nNotas cadastradas:");

                        for (int i = 0; i < notas.size(); i++) {
                            System.out.println(i + " - " + notas.get(i));
                        }

                        System.out.print("Digite a posição da nota que deseja remover: ");
                        int posicao = sc.nextInt();

                        if (posicao >= 0 && posicao < notas.size()) {
                            notas.remove(posicao);
                            System.out.println("Nota removida!");
                        } else {
                            System.out.println("Posição inválida!");
                        }
                    }
                    break;

                case 3:
                    if (notas.isEmpty()) {
                        System.out.println("Não existem notas cadastradas.");
                    } else {
                        System.out.println("\nNotas:");

                        for (int i = 0; i < notas.size(); i++) {
                            System.out.println(i + " - " + notas.get(i));
                        }
                    }
                    break;

                case 4:
                    if (notas.isEmpty()) {
                        System.out.println("Não existem notas cadastradas.");
                    } else {
                        double soma = 0;

                        for (double n : notas) {
                            soma += n;
                        }

                        double media = soma / notas.size();

                        System.out.printf("Média: %.2f%n", media);
                    }
                    break;

                case 5:
                    Collections.sort(notas);
                    System.out.println("Notas ordenadas!");
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}