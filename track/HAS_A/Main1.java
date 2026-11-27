public class Main1 {

    public static void main(String[] args) {
        Mobile m;
        m = new Mobile();
        Charger c;
        c = new Charger();
        m.hasA(c);
        c.getCharger();
        m = null;
        m.o.checkOS();
        c.getCharger();
    }

}
