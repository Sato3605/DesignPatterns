public class RiskProcessor {
    private RiskStrategy strategy;
    private RiskContext context;

    public RiskProcessor(RiskContext context) {
        this.context = context;
    }

    public void setStrategy(RiskStrategy strategy) {
        this.strategy = strategy;
    }

    public void process() {
        System.out.println(strategy.calcular(context));
    }
}