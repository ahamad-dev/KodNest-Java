
public class PrintNumber implements Runnable {
    @Override
    public void run() {
        System.out.println("Printing Number activity started");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {

            }
        }
        System.out.println("Printing Number activity ended");
    }
}
