import java.util.Scanner;

public class Addition implements Runnable {
    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Addition Activity started");
        System.out.println("Enter the Number A: ");
        int A = sc.nextInt();
        System.out.println("Enter the Number B: ");
        int B = sc.nextInt();
        int res = A + B;
        System.out.println("Addition result is: " + res);
        System.out.println("Addition activity is completed");
    }
}
