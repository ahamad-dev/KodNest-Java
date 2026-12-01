import java.util.ArrayList;
import java.util.ListIterator;

public class prg2 {
     public static void main(String[] args) {
        ArrayList al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        ListIterator itl=al.listIterator();
        while (itl.hasNext()) {
            System.out.print(itl.next()+" ");
        }
        System.out.println();
        System.out.println("Backward");
        while (itl.hasPrevious()) {
            System.out.print(itl.previous()+" ");
        }
     }
}
