import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n1 value");
        int n1 = sc.nextInt();
        System.out.println("Enter n2 value");
        int n2 = sc.nextInt();
        int n3 = n1 + n2;
        System.out.println(n3);
    }
}
