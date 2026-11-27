public class Main {
public static void main(String[] args){
    Printer pr=new Printer();
    Thread t1=new Thread(pr);
    Thread t2=new Thread(pr);
    Thread t3=new Thread(pr);
    t1.setName("Java Developer");
    t2.setName("Python Developer");
    t3.setName("c Developer");

    t1.start();
    t2.start();
    t3.start();
}    
}
