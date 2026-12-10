package cstsystem;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CSTSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue<Ticket> vipQueue = new LinkedList<>();
        Queue<Ticket> regularQueue = new LinkedList<>();
        LinkedList<User> users = new LinkedList<>();

        System.out.println("Accounts and tickets reset when the program exits.");
        users.add(createAdminAccount(input));
        System.out.println("Administrator account created.");
        waitForEnter(input);

        int nextId = 1;
        boolean running = true;

        while (running) {
            clearScreen();
            printHeader("CUSTOMER SERVICE TICKETING SYSTEM");
            System.out.println("1. Log in");
            System.out.println("2. Sign up as staff");
            System.out.println("3. Exit");
            int choice = readChoice(input);

            if (choice == 1) {
                User user = logIn(input, users);
                if (user != null) {
                    if (user.role.equals("admin")) {
                        nextId = adminMenu(input, users, vipQueue, regularQueue, nextId, user);
                    } else {
                        staffMenu(input, vipQueue, regularQueue, user);
                    }
                } else {
                    waitForEnter(input);
                }
            } else if (choice == 2) {
                signUpAsStaff(input, users);
                waitForEnter(input);
            } else if (choice == 3) {
                running = false;
            } else {
                System.out.println("Invalid choice, try again.");
                waitForEnter(input);
            }
        }

        System.out.println("Goodbye!");
    }

    private static User createAdminAccount(Scanner input) {
        System.out.println("Create the first administrator account.");
        String username = "";
        while (username.length() == 0) {
            System.out.print("Admin username: ");
            username = input.nextLine().trim();
        }

        String password = "";
        while (password.length() == 0) {
            System.out.print("Admin password: ");
            password = input.nextLine();
        }

        return new User(username, password, "admin", true);
    }

    private static int readChoice(Scanner input) {
        System.out.print("Choose: ");
        try {
            return Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static User logIn(Scanner input, LinkedList<User> users) {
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

    private static void signUpAsStaff(Scanner input, LinkedList<User> users) {
        System.out.print("Choose a username: ");
        String username = input.nextLine().trim();

        if (username.length() == 0 || findUser(users, username) != null) {
            System.out.println("Username is empty or already in use.");
            return;
        }

        System.out.print("Choose a password: ");
        String password = input.nextLine();
        if (password.length() == 0) {
            System.out.println("Password cannot be empty.");
            return;
        }

        users.add(new User(username, password, "staff", false));
        System.out.println("Staff signup submitted. An admin must approve it.");
    }

    private static User findUser(LinkedList<User> users, String username) {
        for (User user : users) {
            if (user.username.equals(username)) {
                return user;
            }
        }
        return null;
    }

    private static int adminMenu(Scanner input, LinkedList<User> users,
            Queue<Ticket> vipQueue, Queue<Ticket> regularQueue, int nextId, User user) {
        while (true) {
            clearScreen();
            printHeader("ADMIN MENU");
            System.out.println("Welcome, " + user.username + ".");
            System.out.println("1. Create and assign ticket");
            System.out.println("2. View all tickets");
            System.out.println("3. Resolve next ticket");
            System.out.println("4. Review staff signups");
            System.out.println("5. View all users");
            System.out.println("6. Log out");
            int choice = readChoice(input);

            if (choice == 1) {
                nextId = createTicket(input, users, vipQueue, regularQueue, nextId);
            } else if (choice == 2) {
                showAllTickets(vipQueue, regularQueue);
            } else if (choice == 3) {
                resolveNextTicket(vipQueue, regularQueue);
            } else if (choice == 4) {
                approveStaffSignup(input, users);
            } else if (choice == 5) {
                showUsers(users);
            } else if (choice == 6) {
                return nextId;
            } else {
                System.out.println("Invalid choice, try again.");
            }
            waitForEnter(input);
        }
    }

    private static int createTicket(Scanner input, LinkedList<User> users,
            Queue<Ticket> vipQueue, Queue<Ticket> regularQueue, int nextId) {
        String assignedTo = chooseStaffAssignment(input, users);
        if (assignedTo == null) {
            return nextId;
        }

        System.out.print("Customer name: ");
        String name = input.nextLine();
        System.out.print("Problem: ");
        String problem = input.nextLine();
        System.out.print("Is this a VIP (y/n): ");
        boolean isVip = input.nextLine().trim().equalsIgnoreCase("y");

        Ticket ticket = new Ticket(nextId, name, problem, isVip, assignedTo);
        if (isVip) {
            vipQueue.add(ticket);
        } else {
            regularQueue.add(ticket);
        }
        System.out.println("Ticket #" + nextId + " added.");
        return nextId + 1;
    }

    private static String chooseStaffAssignment(Scanner input, LinkedList<User> users) {
        boolean hasStaff = false;
        for (User user : users) {
            if (user.role.equals("staff") && user.approved) {
                System.out.println("Approved staff: " + user.username);
                hasStaff = true;
            }
        }

        if (!hasStaff) {
            System.out.println("No approved staff; ticket will be assigned to admin.");
            return "admin";
        }

        System.out.print("Assign to staff username, or press Enter for admin: ");
        String assignedTo = input.nextLine().trim();
        if (assignedTo.length() == 0) {
            return "admin";
        }

        User user = findUser(users, assignedTo);
        if (user == null || !user.role.equals("staff") || !user.approved) {
            System.out.println("That is not an approved staff account.");
            return null;
        }
        return assignedTo;
    }

    private static void showAllTickets(Queue<Ticket> vipQueue, Queue<Ticket> regularQueue) {
        System.out.println("--- VIP Queue (" + vipQueue.size() + ") ---");
        for (Ticket ticket : vipQueue) {
            System.out.println(ticket);
        }
        System.out.println("--- Regular Queue (" + regularQueue.size() + ") ---");
        for (Ticket ticket : regularQueue) {
            System.out.println(ticket);
        }
    }

    private static void resolveNextTicket(Queue<Ticket> vipQueue, Queue<Ticket> regularQueue) {
        Ticket ticket = null;
        if (!vipQueue.isEmpty()) {
            ticket = vipQueue.remove();
        } else if (!regularQueue.isEmpty()) {
            ticket = regularQueue.remove();
        }

        if (ticket == null) {
            System.out.println("No tickets to resolve.");
        } else {
            System.out.println("Resolved: " + ticket);
        }
    }

    private static void approveStaffSignup(Scanner input, LinkedList<User> users) {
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

        System.out.print("Username to approve: ");
        User user = findUser(users, input.nextLine().trim());
        if (user == null || !user.role.equals("staff") || user.approved) {
            System.out.println("No matching pending staff signup.");
            return;
        }

        user.approved = true;
        System.out.println(user.username + " is approved.");
    }

    private static void showUsers(LinkedList<User> users) {
        System.out.println("--- Users ---");
        for (User user : users) {
            String status = "approved";
            if (!user.approved) {
                status = "pending approval";
            }
            System.out.println(user.username + " [" + user.role + ", " + status + "]");
        }
    }

    private static void staffMenu(Scanner input, Queue<Ticket> vipQueue,
            Queue<Ticket> regularQueue, User user) {
        while (true) {
            clearScreen();
            printHeader("STAFF MENU");
            System.out.println("Welcome, " + user.username + ".");
            System.out.println("1. View my assigned tickets");
            System.out.println("2. Resolve my next assigned ticket");
            System.out.println("3. Log out");
            int choice = readChoice(input);

            if (choice == 1) {
                showAssignedTickets(vipQueue, regularQueue, user.username);
            } else if (choice == 2) {
                resolveAssignedTicket(vipQueue, regularQueue, user.username);
            } else if (choice == 3) {
                return;
            } else {
                System.out.println("Invalid choice, try again.");
            }
            waitForEnter(input);
        }
    }

    private static void clearScreen() {
        if (System.console() != null) {
            System.out.print("\u001B[2J\u001B[H");
            System.out.flush();
        }
    }

    private static void printHeader(String title) {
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

    private static void waitForEnter(Scanner input) {
        System.out.println();
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }

    private static void showAssignedTickets(Queue<Ticket> vipQueue,
            Queue<Ticket> regularQueue, String username) {
        int count = 0;
        count += showAssignedQueue("VIP", vipQueue, username);
        count += showAssignedQueue("Regular", regularQueue, username);
        if (count == 0) {
            System.out.println("No tickets are assigned to you.");
        }
    }

    private static int showAssignedQueue(String name, Queue<Ticket> queue, String username) {
        int count = 0;
        System.out.println("--- " + name + " tickets ---");
        for (Ticket ticket : queue) {
            if (ticket.assignedTo.equals(username)) {
                System.out.println(ticket);
                count++;
            }
        }
        return count;
    }

    private static void resolveAssignedTicket(Queue<Ticket> vipQueue,
            Queue<Ticket> regularQueue, String username) {
        Ticket ticket = findAssignedTicket(vipQueue, username);
        if (ticket != null) {
            vipQueue.remove(ticket);
        } else {
            ticket = findAssignedTicket(regularQueue, username);
            if (ticket != null) {
                regularQueue.remove(ticket);
            }
        }

        if (ticket == null) {
            System.out.println("No tickets are assigned to you.");
        } else {
            System.out.println("Resolved: " + ticket);
        }
    }

    private static Ticket findAssignedTicket(Queue<Ticket> queue, String username) {
        for (Ticket ticket : queue) {
            if (ticket.assignedTo.equals(username)) {
                return ticket;
            }
        }
        return null;
    }
}
