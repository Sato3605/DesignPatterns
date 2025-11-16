public abstract class Validador {

    protected Validador proximo;
    protected static int falhas = 0;

    public Validador definirProximo(Validador v) {
        this.proximo = v;
        return v;
    }

    public final void validar(Documento doc) throws Exception {

        if (falhas >= 3) {
            throw new Exception("CIRCUIT BREAKER ATIVADO!");
        }

        boolean ok = executar(doc);

        if (!ok) falhas++;

        if (falhas >= 3) {
            throw new Exception("CIRCUIT BREAKER ATIVADO!");
        }

        if (ok && proximo != null)
            proximo.validar(doc);
    }

    protected abstract boolean executar(Documento doc) throws Exception;
}
