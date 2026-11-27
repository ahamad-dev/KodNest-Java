public class DLApplication {
    public static void main(String[] args) {
        DrivingLicence dl = new DrivingLicence();
        dl.takeUserAge();
        try {
            dl.verify();
        } catch (OverAgeException | UnderAgeException e) {
            e.printStackTrace();
        }
    }
}
