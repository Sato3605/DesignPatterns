public class ExpectedShortfall implements RiskStrategy {
    @Override
    public String calcular(RiskContext context) {
        return "[ES] Calculando Expected Shortfall com volatilidade " + context.getVolatility();
    }
}