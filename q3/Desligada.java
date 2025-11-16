public class Desligada implements EstadoUsina {
    @Override
    public void verificarTransicao(UsinaContext ctx) {
        if (!ctx.isModoManutencao())
            ctx.setEstado(new OperacaoNormal());
    }

    @Override
    public String getNome() { return "DESLIGADA"; }
}
