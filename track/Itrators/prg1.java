import java.util.ArrayList;
import java.util.Iterator;

public class prg1 {
    public static void main(String[] args) {
        ArrayList al=new ArrayList<>();
        al.add(100);
        al.add(50);
        al.add(150);
        al.add(25);
        al.add(125);
        al.add(75);
        al.add(175);
        al.add(150);
        System.out.println(al);
        System.out.println("Using for-loop");
        for(int i=0;i<al.size();i++){
            System.out.print(al.get(i)+" ");
        }
        System.out.println("Using  adv for-loop");
        for(Object n:al){
            System.out.print(n+" ");
        }


        System.out.println("Using iterator................");
        Iterator itr=al.iterator();
        System.out.println(itr.hasNext());
        System.out.println(itr.next());
        while (itr.hasNext()) {
            System.out.print(itr.next()+" ");
        }
        
    }
}
