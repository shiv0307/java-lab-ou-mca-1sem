import java.io.FileInputStream;
import java.io.IOException;

class FileMergeDemo {
    public static void main(String[] args) {

        try {
            FileInputStream fin1 = new FileInputStream("file1.txt");
            FileInputStream fin2 = new FileInputStream("file2.txt");

            int ch;

            System.out.println("Contents of File 1:");
            while ((ch = fin1.read()) != -1) {
                System.out.print((char) ch);
            }

            System.out.println("\n\nContents of File 2:");
            while ((ch = fin2.read()) != -1) {
                System.out.print((char) ch);
            }

            fin1.close();
            fin2.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
