import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

// Customer Service Ticketing System
// Shows how a Queue works (FIFO = First In, First Out)
// VIP tickets are kept in a separate queue and are handled first.

public class CSTSystem {

    static class Ticket {
        int id;
        String customerName;
        String problem;
        boolean isVip;

        Ticket(int id, String customerName, String problem, boolean isVip) {
            this.id = id;
            this.customerName = customerName;
            this.problem = problem;
            this.isVip = isVip;
        }

        public String toString(){
            String type = "Regular";
            if (isVip) {
                type = "VIP";
            }
            return String.format("Ticket #%d [%s] %s - %s", id, type, customerName, problem);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Queue<Ticket> vipQueue = new LinkedList<>();
        Queue<Ticket> regularQueue = new LinkedList<>();

        int nextId = 1;
        int choice = 0;

        while (choice != 5) {
            System.out.println();
            System.out.println("----- CUSTOMER SERVICE TICKETING SYSTEM -----");
            System.out.println("1. Add new ticket");
            System.out.println("2. Resolve next ticket");
            System.out.println("3. View next ticket");
            System.out.println("4. Show all waiting tickets");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = Integer.parseInt(input.nextLine());

            if (choice == 1) {
                // add ticket to the back of the queue
                System.out.print("Customer name: ");
                String name = input.nextLine();
                System.out.print("Problem: ");
                String problem = input.nextLine();
                System.out.print("Is this a VIP (y/n): ");
                String isVip = input.nextLine();

                if (isVip.equals("y")) {
                    Ticket t = new Ticket(nextId, name, problem, true);
                    vipQueue.add(t); // add to back of VIP Queue
                } else {
                    Ticket t = new Ticket(nextId, name, problem, false );
                    regularQueue.add(t); // add to back of regular Queue
                }
                System.out.printf("Ticket #%d added!\n", nextId);
                nextId++;
            } else if (choice ==2) {
                // remove from the front of the queue
                // VIP queue goes first
                if (!vipQueue.isEmpty()) {
                    Ticket t = vipQueue.remove();
                    System.out.printf("Resolved: %s\n", t);
                } else if (!regularQueue.isEmpty()) {
                    Ticket t = regularQueue.remove();
                    System.out.printf("Resolved: %s\n", t);
                } else {
                    System.out.printf("No tickets to resolve.\n");
                }

            } else if (choice == 3){
                // peek only looks at the frontm it does not remove 
                if (!vipQueue.isEmpty()) {
                    System.out.printf("Next: %s\n", vipQueue.peek());
                } else if (!regularQueue.isEmpty()) {
                    System.out.printf("Next: %s\n", regularQueue.peek());
                } else {
                    System.out.printf("Queue is empty\n");
                }

            } else if (choice == 4){
                System.out.printf("--- VIP Queue (%d) ---\n", vipQueue.size());
                for(Ticket t : vipQueue) {
                    System.out.println(t);
                }
                System.out.printf("--- Regular Queue (%d) ---\n", regularQueue.size());
                for(Ticket t : regularQueue) {
                    System.out.println(t);
                }

            } else if (choice == 5) {
                System.out.println("Goodbye!");

            } else {
                System.out.println("Invalid choice, try again.");

            }

        }
        
    }
}
