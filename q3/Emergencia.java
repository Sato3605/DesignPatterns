public class Emergencia implements EstadoUsina {

    @Override
    public void verificarTransicao(UsinaContext ctx) {
        // Estado final
    }

    @Override
    public String getNome() { return "EMERGENCIA"; }
}