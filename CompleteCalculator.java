
import java.util.Scanner;

public class CompleteCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double num1, num2, result;
        char operator;
        char choice;

        System.out.println("===== JAVA CALCULATOR =====");

        do {
            System.out.print("\nEnter first number: ");
            num1 = input.nextDouble();

            System.out.print("Enter operator (+, -, *, /, %): ");
            operator = input.next().charAt(0);

            System.out.print("Enter second number: ");
            num2 = input.nextDouble();

            switch (operator) {

                case '+':
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;

                case '-':
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;

                case '*':
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;

                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                    } else {
                        System.out.println("Error: Cannot divide by zero!");
                    }
                    break;

                case '%':
                    result = num1 % num2;
                    System.out.println("Result: " + result);
                    break;

                default:
                    System.out.println("Invalid operator!");
            }

            System.out.print("\nDo you want to calculate again? (Y/N): ");
            choice = input.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("\nThank you for using the calculator!");

        input.close();
    }
}
