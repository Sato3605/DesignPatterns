public class Main {
    public static void main(String[] args) {

        RiskContext ctx = new RiskContext(500000, 0.32, 0.99);
        RiskProcessor processor = new RiskProcessor(ctx);

        processor.setStrategy(new ValueAtRisk());
        processor.process();

        processor.setStrategy(new ExpectedShortfall());
        processor.process();

        processor.setStrategy(new StressTesting());
        processor.process();
    }
}