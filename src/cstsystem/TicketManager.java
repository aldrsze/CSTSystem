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
        String assignedTo = staff.chooseTicketAssignee(adminUsername);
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

        System.out.println("Leave a field empty to keep its current value.");
        System.out.print("Customer name [" + ticket.customerName + "]: ");
        String name = input.nextLine();
        System.out.print("Problem [" + ticket.problem + "]: ");
        String problem = input.nextLine();
        System.out.print("VIP? y/n [" + (ticket.isVip ? "y" : "n") + "]: ");
        boolean isVip = readVipChoice(ticket.isVip);

        System.out.println("Approved staff assignment (enter admin or a username):");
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

    private boolean readVipChoice(boolean currentValue) {
        String choice = input.nextLine().trim();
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
        System.out.print("Assigned to [" + current + "]: ");
        String username = input.nextLine().trim();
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
        vipQueue.remove(ticket);
        regularQueue.remove(ticket);
        System.out.println("Ticket #" + ticket.id + " deleted.");
    }

    private Ticket findById() {
        System.out.print("Ticket ID: ");
        int id;
        try {
            id = Integer.parseInt(input.nextLine());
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
        if (ticket != null) {
            vipQueue.remove(ticket);
        } else {
            ticket = findAssigned(regularQueue, username);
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
}
