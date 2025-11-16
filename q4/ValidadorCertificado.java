public class ValidadorCertificado extends Validador {
    @Override
    protected boolean executar(Documento doc) {
        System.out.println("Validando Certificado...");
        doc.certificadoValido = true;
        return true;
    }
}