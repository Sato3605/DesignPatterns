public class Main {
    public static void main(String[] args) throws Exception {

        Documento doc = new Documento();

        Validador xml = new ValidadorXML();
        Validador cert = new ValidadorCertificado();
        Validador regras = new ValidadorRegrasFiscais();
        Validador bd = new ValidadorBD();
        Validador sefaz = new ValidadorSefaz();

        xml.definirProximo(cert)
           .definirProximo(regras)
           .definirProximo(bd)
           .definirProximo(sefaz);

        try {
            xml.validar(doc);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}