
public class Main {
    public static void main(String[] args) {
        Square s = new Square();
        s.input();
        s.disp();
        // Shape ref=new Shape();//error we cant assiging parent ref to
        Shape ref;
        ref = s;
        ref.disp();
        ref.input();
    }
}
