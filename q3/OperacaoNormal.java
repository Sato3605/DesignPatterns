public class OperacaoNormal implements EstadoUsina {
    @Override
    public void verificarTransicao(UsinaContext ctx) {

        if (ctx.isModoManutencao()) return;

        if (ctx.temperatura > 300)
            ctx.setEstado(new AlertaAmarelo());
    }

    @Override
    public String getNome() { return "OPERACAO_NORMAL"; }
}
