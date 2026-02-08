import arith.ArithmeticOperations;
import java.util.Scanner;

class PackageDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArithmeticOperations obj = new ArithmeticOperations();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Addition       : " + obj.add(a, b));
        System.out.println("Subtraction    : " + obj.sub(a, b));
        System.out.println("Multiplication : " + obj.mul(a, b));
        System.out.println("Division       : " + obj.div(a, b));

        sc.close();
    }
}
