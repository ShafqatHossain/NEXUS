package Default;

import java.io.Serializable;


public abstract class Person implements Serializable {
    private int id;
    private String name;
    private String email;


    public Person(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }


    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }


    public abstract String getInfo();
}
