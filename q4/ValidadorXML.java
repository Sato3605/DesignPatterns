public class ValidadorXML extends Validador {
    @Override
    protected boolean executar(Documento doc) {
        System.out.println("Validando XML...");
        doc.xmlValido = true;
        return true;
    }
}