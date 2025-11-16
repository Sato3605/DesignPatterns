public class ValidadorBD extends Validador {
    @Override
    protected boolean executar(Documento doc) {
        System.out.println("Inserindo no BD...");
        doc.inseridoBD = true;
        return true;
    }
}
