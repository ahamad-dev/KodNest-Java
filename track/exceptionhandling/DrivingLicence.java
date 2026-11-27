import java.util.*;

public class DrivingLicence {
    int age;

    void takeUserAge() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your age: ");
        age = scan.nextInt();
    }

    void verify() throws UnderAgeException, OverAgeException {
        if (age < 18) {
            UnderAgeException uae = new UnderAgeException();
            throw uae;
        } else if (age > 65) {
            throw new OverAgeException();
        } else {
            System.out.println("Driving licence is issued");
        }
    }
}
