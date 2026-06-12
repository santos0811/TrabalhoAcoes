public class HistoricoAcoes {
    private final Acao[] acoes;
    private int topo;

    public HistoricoAcoes(int capacidade) {
        this.acoes = new Acao[capacidade];
        this.topo = -1;
    }

    public boolean inserirAcao(String descricao) {
        if (estaCheio()) {
            return false;
        }

        topo++;
        acoes[topo] = new Acao(descricao);
        return true;
    }

    public Acao desfazerUltimaAcao() {
        if (estaVazio()) {
            return null;
        }

        Acao ultimaAcao = acoes[topo];
        acoes[topo] = null;
        topo--;
        return ultimaAcao;
    }

    public void listarAcoesParaDesfazer() {
        if (estaVazio()) {
            System.out.println("Nao ha acoes para desfazer.");
            return;
        }

        System.out.println("Acoes disponiveis para desfazer:");
        for (int i = topo; i >= 0; i--) {
            System.out.println((topo - i + 1) + ". " + acoes[i].getDescricao());
        }
    }

    public boolean estaVazio() {
        return topo == -1;
    }

    public boolean estaCheio() {
        return topo == acoes.length - 1;
    }

    public int getQuantidadeAcoes() {
        return topo + 1;
    }

    public int getCapacidade() {
        return acoes.length;
    }
}
