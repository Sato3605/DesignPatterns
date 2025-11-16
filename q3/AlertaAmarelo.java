public class AlertaAmarelo implements EstadoUsina {

    private long start = System.currentTimeMillis();

    @Override
    public void verificarTransicao(UsinaContext ctx) {

        if (ctx.isModoManutencao()) return;

        if (ctx.temperatura > 400 &&
                System.currentTimeMillis() - start > 30000)
            ctx.setEstado(new AlertaVermelho());
    }

    @Override
    public String getNome() { return "ALERTA_AMARELO"; }
}