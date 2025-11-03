public class Staff extends User {

    private String role;
    public Staff(String username, String password, String role) {
        super(username, password); // Call the constructor of the superclass User
        this.role = role;

    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}