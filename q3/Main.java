public class Main {
    public static void main(String[] args) throws InterruptedException {

        UsinaContext usina = new UsinaContext();

        usina.temperatura = 350;
        usina.check();

        usina.temperatura = 500;
        Thread.sleep(31000);
        usina.check();

        usina.coolingFail = true;
        usina.check();
    }
}