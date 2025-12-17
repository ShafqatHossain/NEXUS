package Default;

public class Participant extends Person {
    private String studentId;


    public Participant(int id, String name, String email, String studentId) {
        super(id, name, email);
        this.studentId = studentId;
    }


    @Override
    public String getInfo() {
        return "Participant: " + getName() + " (" + studentId + ")";
    }
}
