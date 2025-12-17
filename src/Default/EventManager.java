package Default;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EventManager {
    private List<Event> events = new ArrayList<>();
    private final String FILE = "events.dat";

    public EventManager() {
        load();
    }

    public void addEvent(Event e) {
        events.add(e);
        save();
    }

    // New Delete Method
    public void deleteEvent(Event e) {
        events.remove(e);
        save();
    }

    // New Update Method
    public void updateEvent() {
        save(); // Simply re-saves the list with the modified object data
    }

    public List<Event> getEvents() {
        return events;
    }

    private void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(events);
        } catch (Exception ignored) {}
    }

    private void load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            events = (List<Event>) ois.readObject();
        } catch (Exception ignored) {}
    }
}