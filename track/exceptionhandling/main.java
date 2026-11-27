import java.util.*;

public class main {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = a / b;
        } catch (ArithmeticException e) {
            System.out.println("cannot devide by zero");
        } catch (Exception e) {
            System.out.println("somthing problem");
        }
    }
}
