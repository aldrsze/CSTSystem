package cstsystem;

public class User {
    String username;
    String password;
    String role;
    boolean approved;

    User(String username, String password, String role, boolean approved) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.approved = approved;
    }
}
