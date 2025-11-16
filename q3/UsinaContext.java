public class UsinaContext {
    private EstadoUsina estadoAtual;
    private boolean modoManutencao = false;

    public double temperatura;
    public boolean coolingFail;

    public UsinaContext() {
        this.estadoAtual = new Desligada();
    }

    public void setEstado(EstadoUsina novo) {
        System.out.println("TRANSIÇAO → " + estadoAtual.getNome() + " → " + novo.getNome());
        this.estadoAtual = novo;
    }

    public void ativarManutencao() {
        modoManutencao = true;
        System.out.println("MODO MANUTENÇAO ATIVADO!");
    }

    public void desativarManutencao() {
        modoManutencao = false;
        System.out.println("MODO MANUTENÇAO DESATIVADO!");
    }

    public boolean isModoManutencao() { return modoManutencao; }

    public void check() { estadoAtual.verificarTransicao(this); }
}