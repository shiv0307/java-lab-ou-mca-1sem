import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class FileCopyDemo {
    public static void main(String[] args) {

        try {
            FileInputStream fin = new FileInputStream("source.txt");
            FileOutputStream fout = new FileOutputStream("destination.txt");

            int ch;
            while ((ch = fin.read()) != -1) {
                fout.write(ch);
            }

            fin.close();
            fout.close();

            System.out.println("File copied successfully");
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
