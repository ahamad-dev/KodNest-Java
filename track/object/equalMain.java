
public class equalMain {
    public static void main(String[] args) {
        equalover s1 = new equalover(11, "Arjun");
        equalover s2 = new equalover(12, "Raju");
        equalover s3 = new equalover(11, "Arjun");

        s1.display();
        s2.display();
        s3.display();
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));

    }
}
