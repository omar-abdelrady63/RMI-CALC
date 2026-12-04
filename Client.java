import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {
        Calculator calc = (Calculator) Naming.lookup("rmi://localhost:1099/calc");
        Scanner sc = new Scanner(System.in);

        System.out.print("First number: ");
        double a = sc.nextDouble();
        System.out.print("Operator (+ - * /): ");
        char op = sc.next().charAt(0);
        System.out.print("Second number: ");
        double b = sc.nextDouble();

        double result = 0;
        switch (op) {
            case '+': result = calc.add(a, b); break;
            case '-': result = calc.subtract(a, b); break;
            case '*': result = calc.multiply(a, b); break;
            case '/': result = calc.divide(a, b); break;
        }
        System.out.println("Result = " + result);
    }
}
