package cstsystem;

import java.util.LinkedList;
import java.util.Scanner;

public class StaffManager {
    private final Scanner input;
    private final LinkedList<User> users = new LinkedList<>();

    StaffManager(Scanner input) {
        this.input = input;
    }

    void createAdminAccount() {
        System.out.println("Create the first administrator account.");
        String username = "";
        while (username.isEmpty()) {
            System.out.print("Admin username: ");
            username = input.nextLine().trim();
        }

        String password = "";
        while (password.isEmpty()) {
            System.out.print("Admin password: ");
            password = input.nextLine();
        }
        users.add(new User(username, password, "admin", true));
    }

    User logIn() {
        System.out.print("Username: ");
        String username = input.nextLine().trim();
        System.out.print("Password: ");
        String password = input.nextLine();

        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                if (!user.approved) {
                    System.out.println("Your staff account is waiting for admin approval.");
                    return null;
                }
                return user;
            }
        }
        System.out.println("Invalid username or password.");
        return null;
    }

    void signUp() {
        ConsoleUI.printCancelHint();
        System.out.print("Choose a username (0 to cancel): ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return;
        }
        if (username.isEmpty() || findUser(username) != null) {
            System.out.println("Username is empty or already in use.");
            return;
        }

        System.out.print("Choose a password (0 to cancel): ");
        String password = input.nextLine();
        if (ConsoleUI.isCancel(password)) {
            ConsoleUI.printCancelled();
            return;
        }
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }
        users.add(new User(username, password, "staff", false));
        System.out.println("Staff signup submitted. An admin must approve it.");
    }

    String chooseTicketAssignee(String adminUsername) {
        boolean hasStaff = false;
        for (User user : users) {
            if (user.role.equals("staff") && user.approved) {
                System.out.println("Approved staff: " + user.username);
                hasStaff = true;
            }
        }

        if (!hasStaff) {
            System.out.println("No approved staff; ticket will be assigned to admin.");
            return adminUsername;
        }

        System.out.print("Assign to staff username, Enter for admin, or 0 to cancel: ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return null;
        }
        if (username.isEmpty()) {
            return adminUsername;
        }
        if (!isApprovedStaff(username)) {
            System.out.println("That is not an approved staff account.");
            return null;
        }
        return username;
    }

    boolean isApprovedStaff(String username) {
        User user = findUser(username);
        return user != null && user.role.equals("staff") && user.approved;
    }

    private User findUser(String username) {
        for (User user : users) {
            if (user.username.equals(username)) {
                return user;
            }
        }
        return null;
    }

    void manageAccounts(TicketManager tickets, String adminUsername) {
        while (true) {
            ConsoleUI.clearScreen();
            ConsoleUI.printHeader("STAFF ACCOUNT MANAGEMENT");
            System.out.println("1. Create staff account");
            System.out.println("2. View staff accounts");
            System.out.println("3. Update staff account");
            System.out.println("4. Delete staff account");
            System.out.println("5. Review signup requests");
            System.out.println("6. Back");
            int choice = ConsoleUI.readChoice(input);

            if (choice == 1) {
                createStaffAccount();
            } else if (choice == 2) {
                showStaffAccounts();
            } else if (choice == 3) {
                updateStaffAccount(tickets);
            } else if (choice == 4) {
                deleteStaffAccount(tickets, adminUsername);
            } else if (choice == 5) {
                approveStaffSignup();
            } else if (choice == 6) {
                return;
            } else {
                System.out.println("Invalid choice, try again.");
            }
            ConsoleUI.waitForEnter(input);
        }
    }

    private void createStaffAccount() {
        ConsoleUI.printCancelHint();
        System.out.print("New staff username (0 to cancel): ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return;
        }
        if (username.isEmpty() || findUser(username) != null) {
            System.out.println("Username is empty or already in use.");
            return;
        }

        System.out.print("New staff password (0 to cancel): ");
        String password = input.nextLine();
        if (ConsoleUI.isCancel(password)) {
            ConsoleUI.printCancelled();
            return;
        }
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }
        users.add(new User(username, password, "staff", true));
        System.out.println("Approved staff account created for " + username + ".");
    }

    private void showStaffAccounts() {
        System.out.println("--- Staff Accounts ---");
        boolean found = false;
        for (User user : users) {
            if (user.role.equals("staff")) {
                String status = user.approved ? "approved" : "pending approval";
                System.out.println(user.username + " [" + status + "]");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No staff accounts.");
        }
    }

    private void updateStaffAccount(TicketManager tickets) {
        showStaffAccounts();
        ConsoleUI.printCancelHint();
        System.out.print("Staff username to update (0 to cancel): ");
        String oldUsername = input.nextLine().trim();
        if (ConsoleUI.isCancel(oldUsername)) {
            ConsoleUI.printCancelled();
            return;
        }
        User user = findUser(oldUsername);
        if (user == null || !user.role.equals("staff")) {
            System.out.println("Staff account not found.");
            return;
        }

        System.out.println("Leave a field empty to keep its current value.");
        System.out.print("New username [" + user.username + "] (0 to cancel): ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return;
        }
        if (!username.isEmpty() && !username.equals(user.username)) {
            if (findUser(username) != null) {
                System.out.println("That username is already in use.");
                return;
            }
        }

        System.out.print("New password (0 to cancel): ");
        String password = input.nextLine();
        if (ConsoleUI.isCancel(password)) {
            ConsoleUI.printCancelled();
            return;
        }

        System.out.print("Approved? y/n [" + (user.approved ? "y" : "n") + "], 0 to cancel: ");
        String approval = input.nextLine().trim();
        if (ConsoleUI.isCancel(approval)) {
            ConsoleUI.printCancelled();
            return;
        }

        if (!username.isEmpty() && !username.equals(user.username)) {
            tickets.reassign(user.username, username);
            user.username = username;
        }
        if (!password.isEmpty()) {
            user.password = password;
        }
        if (approval.equalsIgnoreCase("y")) {
            user.approved = true;
        } else if (approval.equalsIgnoreCase("n")) {
            user.approved = false;
        } else if (!approval.isEmpty()) {
            System.out.println("Invalid approval choice; keeping current status.");
        }
        System.out.println("Staff account updated.");
    }

    private void deleteStaffAccount(TicketManager tickets, String adminUsername) {
        showStaffAccounts();
        System.out.print("Staff username to delete (0 to cancel): ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return;
        }
        User user = findUser(username);
        if (user == null || !user.role.equals("staff")) {
            System.out.println("Staff account not found.");
            return;
        }
        if (!ConsoleUI.confirm(input, "Delete staff account " + user.username + "?")) {
            ConsoleUI.printCancelled();
            return;
        }
        tickets.reassign(user.username, adminUsername);
        users.remove(user);
        System.out.println("Staff account deleted; assigned tickets moved to admin.");
    }

    private void approveStaffSignup() {
        boolean hasPending = false;
        for (User user : users) {
            if (user.role.equals("staff") && !user.approved) {
                System.out.println("Pending staff: " + user.username);
                hasPending = true;
            }
        }
        if (!hasPending) {
            System.out.println("No pending staff signups.");
            return;
        }

        System.out.print("Username to approve (0 to cancel): ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return;
        }
        User user = findUser(username);
        if (user == null || !user.role.equals("staff") || user.approved) {
            System.out.println("No matching pending staff signup.");
            return;
        }
        if (!ConsoleUI.confirm(input, "Approve " + user.username + "?")) {
            ConsoleUI.printCancelled();
            return;
        }
        user.approved = true;
        System.out.println(user.username + " is approved.");
    }
}
