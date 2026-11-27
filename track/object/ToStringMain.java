public class ToStringMain {
    public static void main(String[] args) {
        ToStringOver s1 = new ToStringOver(11, "Arjun");
        ToStringOver s2 = new ToStringOver(12, "Raju");
        ToStringOver s3 = new ToStringOver(11, "Arjun");

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        System.out.println(s1.getClass());
        Object s4 = new ToStringOver(22, "Ravi");
        System.out.println(s4.getClass());

    }
}
