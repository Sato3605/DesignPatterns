public class Main {
    public static void main(String[] args) {

        AdaptadorBidirecional adaptador =
                new AdaptadorBidirecional(new SistemaBancarioLegado());

        RespostaModerna resp = adaptador.autorizar("1234-5678", 100, "BRL");

        System.out.println("MODERNO -> Resposta: " + resp.status + " - " + resp.codigoAutorizacao);
    }
}