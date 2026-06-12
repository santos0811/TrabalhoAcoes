import java.util.Scanner;

public class Main {
    private static final int CAPACIDADE_HISTORICO = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HistoricoAcoes historico = new HistoricoAcoes(CAPACIDADE_HISTORICO);
        int opcao;

        do {
            exibirMenu(historico);
            opcao = lerOpcao(scanner);

            switch (opcao) {
                case 1:
                    adicionarAcao(scanner, historico);
                    break;
                case 2:
                    desfazerAcao(historico);
                    break;
                case 3:
                    historico.listarAcoesParaDesfazer();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
                    break;
            }

            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu(HistoricoAcoes historico) {
        System.out.println("=== Sistema de Registro de Acoes ===");
        System.out.println("Capacidade: " + historico.getQuantidadeAcoes() + "/" + historico.getCapacidade());
        System.out.println("1. Inserir uma acao");
        System.out.println("2. Desfazer a ultima acao");
        System.out.println("3. Listar acoes disponiveis para desfazer");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opcao: ");
    }

    private static int lerOpcao(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um numero valido: ");
            scanner.nextLine();
        }

        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    private static void adicionarAcao(Scanner scanner, HistoricoAcoes historico) {
        if (historico.estaCheio()) {
            System.out.println("Nao foi possivel inserir a acao: a estrutura esta cheia.");
            return;
        }

        System.out.print("Digite a descricao da acao: ");
        String descricao = scanner.nextLine().trim();

        if (descricao.isEmpty()) {
            System.out.println("A descricao da acao nao pode ser vazia.");
            return;
        }

        boolean inseriu = historico.inserirAcao(descricao);
        if (inseriu) {
            System.out.println("Acao registrada com sucesso.");
        } else {
            System.out.println("Nao foi possivel inserir a acao: a estrutura esta cheia.");
        }
    }

    private static void desfazerAcao(HistoricoAcoes historico) {
        Acao acaoDesfeita = historico.desfazerUltimaAcao();

        if (acaoDesfeita == null) {
            System.out.println("Nao ha acoes para desfazer.");
            return;
        }

        System.out.println("Ultima acao desfeita: " + acaoDesfeita.getDescricao());
    }
}
