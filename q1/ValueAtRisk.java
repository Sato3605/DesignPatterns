public class ValueAtRisk implements RiskStrategy {
    @Override
    public String calcular(RiskContext context) {
        return "[VAR] Calculando VaR com exposiçao " + context.getExposure();
    }
}
