package cstsystem;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TicketManager {
    private final Scanner input;
    private final Queue<Ticket> vipQueue = new LinkedList<>();
    private final Queue<Ticket> regularQueue = new LinkedList<>();

    TicketManager(Scanner input) {
        this.input = input;
    }

    int create(StaffManager staff, int nextId, String adminUsername) {
        ConsoleUI.printCancelHint();
        String assignedTo = staff.chooseTicketAssignee(adminUsername);
        if (assignedTo == null) {
            return nextId;
        }

        System.out.print("Customer name (0 to cancel): ");
        String name = input.nextLine();
        if (ConsoleUI.isCancel(name)) {
            ConsoleUI.printCancelled();
            return nextId;
        }
        System.out.print("Problem (0 to cancel): ");
        String problem = input.nextLine();
        if (ConsoleUI.isCancel(problem)) {
            ConsoleUI.printCancelled();
            return nextId;
        }
        System.out.print("Is this a VIP (y/n, 0 to cancel): ");
        String vipChoice = input.nextLine();
        if (ConsoleUI.isCancel(vipChoice)) {
            ConsoleUI.printCancelled();
            return nextId;
        }
        boolean isVip = vipChoice.trim().equalsIgnoreCase("y");

        Ticket ticket = new Ticket(nextId, name, problem, isVip, assignedTo);
        add(ticket);
        System.out.println("Ticket #" + nextId + " added.");
        return nextId + 1;
    }

    void showAll() {
        System.out.println("--- VIP Queue (" + vipQueue.size() + ") ---");
        for (Ticket ticket : vipQueue) {
            System.out.println(ticket);
        }
        System.out.println("--- Regular Queue (" + regularQueue.size() + ") ---");
        for (Ticket ticket : regularQueue) {
            System.out.println(ticket);
        }
    }

    void update(StaffManager staff, String adminUsername) {
        showAll();
        Ticket ticket = findById();
        if (ticket == null) {
            return;
        }

        ConsoleUI.printCancelHint();
        System.out.println("Leave a field empty to keep its current value.");
        System.out.print("Customer name [" + ticket.customerName + "] (0 to cancel): ");
        String name = input.nextLine();
        if (ConsoleUI.isCancel(name)) {
            ConsoleUI.printCancelled();
            return;
        }
        System.out.print("Problem [" + ticket.problem + "] (0 to cancel): ");
        String problem = input.nextLine();
        if (ConsoleUI.isCancel(problem)) {
            ConsoleUI.printCancelled();
            return;
        }
        System.out.print("VIP? y/n [" + (ticket.isVip ? "y" : "n") + "], 0 to cancel: ");
        String vipChoice = input.nextLine();
        if (ConsoleUI.isCancel(vipChoice)) {
            ConsoleUI.printCancelled();
            return;
        }
        boolean isVip = readVipChoice(ticket.isVip, vipChoice);

        System.out.println("Approved staff assignment (admin or username; 0 to cancel):");
        String assignedTo = readAssignment(staff, ticket.assignedTo, adminUsername);
        if (assignedTo == null) {
            return;
        }

        if (!name.trim().isEmpty()) {
            ticket.customerName = name;
        }
        if (!problem.trim().isEmpty()) {
            ticket.problem = problem;
        }
        if (ticket.isVip != isVip) {
            vipQueue.remove(ticket);
            regularQueue.remove(ticket);
            ticket.isVip = isVip;
            add(ticket);
        }
        ticket.assignedTo = assignedTo;
        System.out.println("Ticket #" + ticket.id + " updated.");
    }

    private boolean readVipChoice(boolean currentValue, String answer) {
        String choice = answer.trim();
        if (choice.equalsIgnoreCase("y")) {
            return true;
        }
        if (choice.equalsIgnoreCase("n")) {
            return false;
        }
        if (!choice.isEmpty()) {
            System.out.println("Invalid VIP choice; keeping the current value.");
        }
        return currentValue;
    }

    private String readAssignment(StaffManager staff, String current, String adminUsername) {
        System.out.print("Assigned to [" + current + "] (0 to cancel): ");
        String username = input.nextLine().trim();
        if (ConsoleUI.isCancel(username)) {
            ConsoleUI.printCancelled();
            return null;
        }
        if (username.isEmpty()) {
            return current;
        }
        if (username.equalsIgnoreCase("admin")) {
            return adminUsername;
        }
        if (!staff.isApprovedStaff(username)) {
            System.out.println("That is not an approved staff account.");
            return null;
        }
        return username;
    }

    void delete() {
        showAll();
        Ticket ticket = findById();
        if (ticket == null) {
            return;
        }
        if (!ConsoleUI.confirm(input, "Delete ticket #" + ticket.id + "?")) {
            ConsoleUI.printCancelled();
            return;
        }
        vipQueue.remove(ticket);
        regularQueue.remove(ticket);
        System.out.println("Ticket #" + ticket.id + " deleted.");
    }

    private Ticket findById() {
        System.out.print("Ticket ID (0 to cancel): ");
        String answer = input.nextLine().trim();
        if (ConsoleUI.isCancel(answer)) {
            ConsoleUI.printCancelled();
            return null;
        }
        int id;
        try {
            id = Integer.parseInt(answer);
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid ticket ID.");
            return null;
        }

        for (Ticket ticket : vipQueue) {
            if (ticket.id == id) {
                return ticket;
            }
        }
        for (Ticket ticket : regularQueue) {
            if (ticket.id == id) {
                return ticket;
            }
        }
        System.out.println("Ticket not found.");
        return null;
    }

    void resolveNext() {
        Ticket ticket = null;
        if (!vipQueue.isEmpty()) {
            ticket = vipQueue.peek();
        } else if (!regularQueue.isEmpty()) {
            ticket = regularQueue.peek();
        }

        if (ticket == null) {
            System.out.println("No tickets to resolve.");
        } else if (!ConsoleUI.confirm(input, "Resolve ticket #" + ticket.id + "?")) {
            ConsoleUI.printCancelled();
        } else {
            remove(ticket);
            System.out.println("Resolved: " + ticket);
        }
    }

    void showAssigned(String username) {
        int count = showAssignedQueue("VIP", vipQueue, username);
        count += showAssignedQueue("Regular", regularQueue, username);
        if (count == 0) {
            System.out.println("No tickets are assigned to you.");
        }
    }

    private int showAssignedQueue(String title, Queue<Ticket> queue, String username) {
        int count = 0;
        System.out.println("--- " + title + " tickets ---");
        for (Ticket ticket : queue) {
            if (ticket.assignedTo.equals(username)) {
                System.out.println(ticket);
                count++;
            }
        }
        return count;
    }

    void resolveAssigned(String username) {
        Ticket ticket = findAssigned(vipQueue, username);
        if (ticket == null) {
            ticket = findAssigned(regularQueue, username);
        }

        if (ticket == null) {
            System.out.println("No tickets are assigned to you.");
        } else if (!ConsoleUI.confirm(input, "Resolve ticket #" + ticket.id + "?")) {
            ConsoleUI.printCancelled();
        } else {
            remove(ticket);
            System.out.println("Resolved: " + ticket);
        }
    }

    private Ticket findAssigned(Queue<Ticket> queue, String username) {
        for (Ticket ticket : queue) {
            if (ticket.assignedTo.equals(username)) {
                return ticket;
            }
        }
        return null;
    }

    void reassign(String oldUsername, String newUsername) {
        reassignQueue(vipQueue, oldUsername, newUsername);
        reassignQueue(regularQueue, oldUsername, newUsername);
    }

    private void reassignQueue(Queue<Ticket> queue, String oldUsername, String newUsername) {
        for (Ticket ticket : queue) {
            if (ticket.assignedTo.equals(oldUsername)) {
                ticket.assignedTo = newUsername;
            }
        }
    }

    private void add(Ticket ticket) {
        if (ticket.isVip) {
            vipQueue.add(ticket);
        } else {
            regularQueue.add(ticket);
        }
    }

    private void remove(Ticket ticket) {
        vipQueue.remove(ticket);
        regularQueue.remove(ticket);
    }
}
