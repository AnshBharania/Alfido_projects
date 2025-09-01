import java.util.Scanner;

public class Calculator {
    public static double addition(double num1, double num2) {
        double result = num1 + num2;
        System.out.print("RESULT : ");
        return result;
    }

    public static double subtraction(double num1, double num2) {
        double result = num1 - num2;
        System.out.print("RESULT : ");
        return result;
    }

    public static double multiplication(double num1, double num2) {
        double result = num1 * num2;
        System.out.print("RESULT : ");
        return result;
    }

    public static Double division(double num1, double num2) {
        if (num2 == 0) {
            System.out.println("ERROR : DIVISION BY ZERO ");
            return null;
        }
        double result = num1 / num2;
        System.out.print("RESULT : ");
        return result;
    }

    public static void main(String[] args) {
        double num1 = 0;
        double num2 = 0;
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("    ");
            System.out.println("--------CALCULATOR---------");

            System.out.println("\n --------OPTIONS---------\n0. EXIT \n1.ADDITION \n2. SUBTRACTION \n3. MULTIPLICATION " +
                               "\n4. DIVISION  \n ------------------------- \n ENTER YOUR CHOICE : ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice < 0 || choice > 4) {
                System.out.println("THERE ARE ONLY 4 OPTIONS MENTIONED ABOVE. INVALID CHOICE.");

            }
            if (choice == 0) {
                System.out.println("Exiting Calculator.");
                break;
            }
            if (choice > 0 && choice <= 4) {
                System.out.print("ENTER FIRST DIGIT : ");
                num1 = sc.nextDouble();
                System.out.print("ENTER SECOND DIGIT : ");
                num2 = sc.nextDouble();
            }

            if (choice == 1) {
                System.out.println(addition(num1, num2));
            }
            if (choice == 2) {
                System.out.println(subtraction(num1, num2));
            }
            if (choice == 3) {
                System.out.println(multiplication(num1, num2));
            }
            if (choice == 4) {
                System.out.println(division(num1, num2));
            }
        }
    }
}