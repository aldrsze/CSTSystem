package cstsystem;

public class Ticket {
    int id;
    String customerName;
    String problem;
    boolean isVip;
    String assignedTo;

    Ticket(int id, String customerName, String problem, boolean isVip, String assignedTo) {
        this.id = id;
        this.customerName = customerName;
        this.problem = problem;
        this.isVip = isVip;
        this.assignedTo = assignedTo;
    }

    public String toString() {
        String type = "Regular";
        if (isVip) {
            type = "VIP";
        }
        return String.format("Ticket #%d [%s] %s - %s (assigned to %s)",
                id, type, customerName, problem, assignedTo);
    }
}
