public class StressTesting implements RiskStrategy {
    @Override
    public String calcular(RiskContext context) {
        return "[STRESS] Simulando colapso com nível de confiança " + context.getConfidenceLevel();
    }
}