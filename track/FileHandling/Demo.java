import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Demo {
    public static void main(String[] args) throws IOException {
        String path1 = "C:\\Users\\shaik\\Desktop\\test\\input.txt";
        String path2 = "c:\\Users\\shaik\\Desktop\\test\\output.txt";
        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);
        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        System.out.println("Successfull.....................");
        fis.close();
        fos.close();
    }
}
