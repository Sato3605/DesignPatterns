public interface ProcessadorTransacoes {
    RespostaModerna autorizar(String cartao, double valor, String moeda);
}