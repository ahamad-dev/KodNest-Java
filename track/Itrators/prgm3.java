import java.util.ArrayList;
import java.util.Collections;

public class prgm3 {
     public static void main(String[] args) {
        ArrayList al=new ArrayList<>();
     
        al.add(50);
        al.add(10);
        al.add(30);
        al.add(40);
        al.add(20);
        System.out.println("Before Sorting..............");
        System.out.println(al);
        System.out.println("After Sorting...............");
        Collections.sort(al);
        System.out.println(al);
        System.out.println(Collections.max(al));
        System.out.println(Collections.min(al));
        ArrayList al2=new ArrayList<>();
        al2.add("Zooni");
        al2.add("Anu");
        al2.add("Banu");
        al2.add("Raja");
        al2.add("Yuva");
        System.out.println(al2);
        Collections.sort(al2);
        System.out.println("After Soritng................");
        System.out.println(al2);
        
    }
}
