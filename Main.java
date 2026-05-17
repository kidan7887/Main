import model.Device;
import model.Calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("     Welcome to Calculator    ");

        System.out.print("Enter brand: ");
        String brand = scanner.nextLine().trim();

        System.out.print("Enter color: ");
        String color = scanner.nextLine().trim();

        Device device = new Calculator(brand, color);
        device.powerOn();
        device.showInfo();

        Calculator calc = (Calculator) device;
        int choice = 0;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. View History");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice >= 1 && choice <= 4) {
                    System.out.print("Enter first number: ");
                    int a = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Enter second number: ");
                    int b = Integer.parseInt(scanner.nextLine().trim());

                    switch (choice) {
                        case 1 -> System.out.println("Result: " + calc.add(a, b));
                        case 2 -> System.out.println("Result: " + calc.sub(a, b));
                        case 3 -> System.out.println("Result: " + calc.mult(a, b));
                        case 4 -> System.out.println("Result: " + calc.div(a, b));
                    }

                } else if (choice == 5) {
                    calc.showHistory();
                } else if (choice == 6) {
                    System.out.println("Goodbye!");
                } else {
                    System.out.println("Enter 1-6.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 6);

        scanner.close();
    }
}