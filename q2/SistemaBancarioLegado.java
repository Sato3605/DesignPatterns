import java.util.HashMap;

public class SistemaBancarioLegado {

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> params) {
        System.out.println("LEGADO: Processando transação...");
        HashMap<String, Object> resposta = new HashMap<>();
        resposta.put("status", "OK");
        resposta.put("codigoAutorizacao", "ABC-123");
        return resposta;
    }
}