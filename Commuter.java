public class Commuter {
    private int commuterId;
    private String fullName;
    private String email;

    public Commuter(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
}