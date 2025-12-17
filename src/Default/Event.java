package Default;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Event implements Serializable {
    private int eventId;
    private String title;
    private String date;
    private String location;
    private Organizer organizer;
    private List<Participant> participants = new ArrayList<>(); // Association with Participants

    public Event(int eventId, String title, String date, String location, Organizer organizer) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.location = location;
        this.organizer = organizer;
    }

    // Setters for Encapsulation and Update functionality
    public void setTitle(String title) { this.title = title; }
    public void setDate(String date) { this.date = date; }
    public void setLocation(String location) { this.location = location; }

    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getLocation() { return location; }
    public List<Participant> getParticipants() { return participants; }

    public void addParticipant(Participant p) {
        participants.add(p);
    }

    @Override
    public String toString() {
        return title + " (" + date + ") - " + participants.size() + " Participant(s)";
    }
}