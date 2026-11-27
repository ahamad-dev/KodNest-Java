
public class ToStringOver {
    int roll;
    String name;

    @Override
    public String toString() {
        return roll + " " + name;
    }

    ToStringOver(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    void display() {
        System.out.println(roll);
        System.out.println(name);
    }
}
