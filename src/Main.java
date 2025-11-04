import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vetor vetor = new Vetor();

        int opcao;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Inserir aluno");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Exibir maior nota");
            System.out.println("4 - Exibir menor nota");
            System.out.println("5 - Calcular média");
            System.out.println("6 - Pesquisar aluno");
            System.out.println("7 - Excluir aluno");
            System.out.println("8 - Quantidade de alunos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();
                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();
                    vetor.inserir(new Aluno(nome, nota));
                    break;
                case 2:
                    vetor.listarTodos();
                    break;
                case 3:
                    vetor.exibirMaiorNota();
                    break;
                case 4:
                    vetor.exibirMenorNota();
                    break;
                case 5:
                    vetor.calcularMedia();
                    break;
                case 6:
                    System.out.print("Nome do aluno: ");
                    String nomeBusca = sc.nextLine();
                    boolean encontrado = vetor.pesquisarPorNome(nomeBusca);
                    System.out.println(encontrado ? "Aluno encontrado!" : "Aluno não encontrado.");
                    break;
                case 7:
                    System.out.print("Nome do aluno para excluir: ");
                    String nomeExcluir = sc.nextLine();
                    vetor.excluirPorNome(nomeExcluir);
                    break;
                case 8:
                    System.out.println("Quantidade de alunos: " + vetor.quantidadeAlunos());
                    break;
                case 0:
                    System.out.println("Encerrando programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
