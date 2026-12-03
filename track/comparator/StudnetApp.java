import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class StudnetApp {
    public static void main(String[] args) {
        Student s1=new Student(11, "Amith", 80.5);
        Student s2=new Student(12, "Rohit", 70.5);
        Student s3=new Student(13, "Mohit", 60.5);
ArrayList al=new ArrayList<>();
al.add(s1);
al.add(s2);
al.add(s3);
System.out.println(al);
Collections.sort(al);

System.out.println(al);
    }
}
