public class main {
    public static void main(String[] args) {
        Addition ad = new Addition();
        PrintNumber pn = new PrintNumber();
        Printchar pc = new Printchar();
        Thread t1 = new Thread(ad);
        Thread t2 = new Thread(pn);
        Thread t3 = new Thread(pc);
        t1.start();
        t2.start();
        t3.start();
    }
}