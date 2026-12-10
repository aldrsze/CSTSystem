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
}
