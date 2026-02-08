import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class URLDemo {
    public static void main(String[] args) {

        try {
            URL url = new URL("https://www.amazon.com");

            BufferedReader br =
                    new BufferedReader(new InputStreamReader(url.openStream()));

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
