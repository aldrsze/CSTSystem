package cstsystem;

import java.util.Scanner;

public class ConsoleUI {

    static int readChoice(Scanner input) {
        System.out.print("Choose: ");
        try {
            return Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    static void clearScreen() {
        if (System.console() != null) {
            System.out.print("\u001B[2J\u001B[H");
            System.out.flush();
        }
    }

    static void printHeader(String title) {
        if (System.console() == null) {
            System.out.println("----------------------------------------");
            System.out.println("  " + title);
            System.out.println("----------------------------------------");
            return;
        }
        System.out.println("════════════════════════════════════════");
        System.out.println("  " + title + "  ");
        System.out.println("════════════════════════════════════════");
    }

    static void waitForEnter(Scanner input) {
        System.out.println();
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }

    static boolean isCancel(String value) {
        return value.trim().equals("0");
    }

    static boolean confirm(Scanner input, String action) {
        System.out.print(action + " (y to confirm, 0 to cancel): ");
        return input.nextLine().trim().equalsIgnoreCase("y");
    }

    static void printCancelled() {
        System.out.println("Action cancelled.");
    }

    static void printCancelHint() {
        System.out.println("Enter 0 at any prompt to cancel.");
    }
}
