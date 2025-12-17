package Default;

public class Organizer extends Person {
    private String role;


    public Organizer(int id, String name, String email, String role) {
        super(id, name, email);
        this.role = role;
    }


    @Override
    public String getInfo() {
        return "Organizer: " + getName() + " (" + role + ")";
    }
}
