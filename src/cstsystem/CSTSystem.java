package cstsystem;

import java.util.Scanner;

public class CSTSystem {

    public static void main(String[] args) {
        ConsoleUI.clearScreen();
        Scanner input = new Scanner(System.in);
        StaffManager staff = new StaffManager(input);
        TicketManager tickets = new TicketManager(input);

        System.out.println("Accounts and tickets reset when the program exits.");
        staff.createAdminAccount();
        System.out.println("Administrator account created.");
        ConsoleUI.waitForEnter(input);

        boolean running = true;
        int nextId = 1;
        while (running) {
            ConsoleUI.clearScreen();
            ConsoleUI.printHeader("CUSTOMER SERVICE TICKETING SYSTEM");
            System.out.println("1. Log in");
            System.out.println("2. Sign up as staff");
            System.out.println("3. Exit");
            int choice = ConsoleUI.readChoice(input);

            if (choice == 1) {
                User user = staff.logIn();
                if (user != null) {
                    if (user.role.equals("admin")) {
                        nextId = adminMenu(input, staff, tickets, nextId, user);
                    } else {
                        staffMenu(input, tickets, user);
                    }
                } else {
                    ConsoleUI.waitForEnter(input);
                }
            } else if (choice == 2) {
                staff.signUp();
                ConsoleUI.waitForEnter(input);
            } else if (choice == 3) {
                running = false;
            } else {
                System.out.println("Invalid choice, try again.");
                ConsoleUI.waitForEnter(input);
            }
        }

        System.out.println("Goodbye!");
    }

    private static int adminMenu(Scanner input, StaffManager staff,
            TicketManager tickets, int nextId, User user) {
        while (true) {
            ConsoleUI.clearScreen();
            ConsoleUI.printHeader("ADMIN MENU");
            System.out.println("Welcome, " + user.username + ".");
            System.out.println("1. Create ticket");
            System.out.println("2. View all tickets");
            System.out.println("3. Update ticket");
            System.out.println("4. Delete ticket");
            System.out.println("5. Resolve next ticket");
            System.out.println("6. Manage staff accounts");
            System.out.println("7. Log out");
            int choice = ConsoleUI.readChoice(input);

            if (choice == 1) {
                nextId = tickets.create(staff, nextId, user.username);
            } else if (choice == 2) {
                tickets.showAll();
            } else if (choice == 3) {
                tickets.update(staff, user.username);
            } else if (choice == 4) {
                tickets.delete();
            } else if (choice == 5) {
                tickets.resolveNext();
            } else if (choice == 6) {
                staff.manageAccounts(tickets, user.username);
            } else if (choice == 7) {
                return nextId;
            } else {
                System.out.println("Invalid choice, try again.");
            }
            ConsoleUI.waitForEnter(input);
        }
    }

    private static void staffMenu(Scanner input, TicketManager tickets, User user) {
        while (true) {
            ConsoleUI.clearScreen();
            ConsoleUI.printHeader("STAFF MENU");
            System.out.println("Welcome, " + user.username + ".");
            System.out.println("1. View my assigned tickets");
            System.out.println("2. Resolve my next assigned ticket");
            System.out.println("3. Log out");
            int choice = ConsoleUI.readChoice(input);

            if (choice == 1) {
                tickets.showAssigned(user.username);
            } else if (choice == 2) {
                tickets.resolveAssigned(user.username);
            } else if (choice == 3) {
                return;
            } else {
                System.out.println("Invalid choice, try again.");
            }
            ConsoleUI.waitForEnter(input);
        }
    }
}
