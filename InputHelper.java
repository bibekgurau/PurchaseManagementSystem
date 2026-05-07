import java.util.Scanner;

public class InputHelper {

    // Get non-empty string
    public static String getNonEmptyString(Scanner sc, String message) {
        String input;
        do {
            System.out.print(message);
            input = sc.nextLine().trim();
            if (input.isEmpty()) System.out.println("Error: Input cannot be empty.");
        } while (input.isEmpty());
        return input;
    }

    // Get positive integer
    public static int getPositiveInt(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());
                if (value > 0) return value;
                System.out.println("Error: Must be > 0.");
            } catch (Exception e) {
                System.out.println("Error: Enter a number.");
            }
        }
    }

    // Get positive double
    public static double getPositiveDouble(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());
                if (value > 0) return value;
                System.out.println("Error: Must be > 0.");
            } catch (Exception e) {
                System.out.println("Error: Enter a number.");
            }
        }
    }

    // Menu choice
    public static int getMenuChoice(Scanner sc, int min, int max) {
        while (true) {
            try {
                System.out.print("Choose option: ");
                int choice = Integer.parseInt(sc.nextLine());
                if (choice >= min && choice <= max) return choice;
                System.out.println("Error: Choose between " + min + " and " + max);
            } catch (Exception e) {
                System.out.println("Error: Invalid input.");
            }
        }
    }
}