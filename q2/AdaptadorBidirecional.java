import java.util.HashMap;

public class AdaptadorBidirecional implements ProcessadorTransacoes {

    private SistemaBancarioLegado legado;

    public AdaptadorBidirecional(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    private int converterMoeda(String moeda) {
        switch (moeda) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
        }
        return -1;
    }

    @Override
    public RespostaModerna autorizar(String cartao, double valor, String moeda) {

        HashMap<String, Object> params = new HashMap<>();
        params.put("cartao", cartao);
        params.put("valor", valor);
        params.put("moedaCodificada", converterMoeda(moeda));

        // Campo obrigatório no legado
        params.put("canal", "E_COMMERCE");

        HashMap<String, Object> respostaLegado = legado.processarTransacao(params);

        return new RespostaModerna(
                (String) respostaLegado.get("status"),
                (String) respostaLegado.get("codigoAutorizacao")
        );
    }
}