public class ValidadorSefaz extends Validador {
    @Override
    protected boolean executar(Documento doc) throws Exception {

        if (!doc.regrasValidas) return false;

        System.out.println("Consultando SEFAZ...");

        // simulate fail
        boolean ok = false;

        if (!ok) {
            if (doc.inseridoBD) {
                System.out.println("Rollback BD!");
                doc.inseridoBD = false;
            }
        }

        return ok;
    }
}