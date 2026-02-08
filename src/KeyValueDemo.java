import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class KeyValueDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> map = new HashMap<>();

        System.out.print("Enter number of entries: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter key: ");
            int key = sc.nextInt();

            System.out.print("Enter value: ");
            String value = sc.next();

            map.put(key, value);
        }

        System.out.println("\nKey - Value Pairs:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        sc.close();
    }
}

