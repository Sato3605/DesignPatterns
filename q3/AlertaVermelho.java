public class AlertaVermelho implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaContext ctx) {

        if (ctx.isModoManutencao()) return;

        if (ctx.coolingFail)
            ctx.setEstado(new Emergencia());
    }

    @Override
    public String getNome() { return "ALERTA_VERMELHO"; }
}