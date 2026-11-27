import java.util.Scanner;

public class Activity extends Thread {
@Override 
public void run(){
    String threadName=Thread.currentThread().getName();
    if(threadName.equals("ADD")){
        Addition();
    }
    else if(threadName.equals("CHAR")){
       printchar();
    }
    else{
        printNUM();
    }
}    
void Addition(){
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
void printchar(){
     System.out.println("Printing Character activity started");
        for (char i = 'A'; i <= 'G'; i++) {
            System.out.println(i);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {

            }
        }
        System.out.println("Printing character activity ended");
}
void printNUM(){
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
