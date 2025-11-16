public class ValidadorRegrasFiscais extends Validador {
    @Override
    protected boolean executar(Documento doc) throws Exception {
        if (!doc.xmlValido || !doc.certificadoValido) return false;

        System.out.println("Validando Regras Fiscais...");
        doc.regrasValidas = true;
        return true;
    }
}