import java.util.Scanner;
import java.util.Locale;
public class Main{
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

            double result;
            char resp;

        do {
            System.out.println("Simple calculator");

            System.out.println("+ addition");
            System.out.println("- subtraction");
            System.out.println("* multiplication");
            System.out.println("/ division");
            String operation = sc.next();

            System.out.println("input your frist number");
            double numberOne = sc.nextDouble();
            System.out.println("input your second number");
            double numberTwo = sc.nextDouble();


            switch (operation) {
                case "+":
                    result = numberOne + numberTwo;
                    System.out.println((int) result);
                    break;
                case "-":
                    result = numberOne - numberTwo;
                    System.out.println((int) result);
                    break;
                case "*":
                    result = numberOne * numberTwo;
                    System.out.println((int) result);
                    break;
                case "/":
                    if (numberTwo == 0) {
                        System.out.println("Erro...");
                    } else {
                        System.out.println(numberOne / numberTwo);
                        break;
                    }
                default:
                    System.out.println("invalid input");
            }

            System.out.println("continue? (y/n)");
             resp = sc.next().charAt(0);
        }while(resp!='n');
        sc.close();
    }
}
