package Default;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MainApp extends Application {
    private EventManager manager = new EventManager();

    @Override
    public void start(Stage stage) {
        Label heading = new Label("NEXUS");
        heading.setFont(Font.font(22));

        // Event Input Fields
        TextField titleField = new TextField(); titleField.setPromptText("Event Title");
        TextField dateField = new TextField(); dateField.setPromptText("Date (DD/MM/YYYY)");
        TextField locationField = new TextField(); locationField.setPromptText("Location");
        TextField organizerField = new TextField(); organizerField.setPromptText("Organizer Name");

        // Participant Input Fields
        TextField pNameField = new TextField(); pNameField.setPromptText("Participant Name");
        TextField pIdField = new TextField(); pIdField.setPromptText("Student ID");

        Button addButton = new Button("Add Event");
        Button updateButton = new Button("Update Selected");
        Button deleteButton = new Button("Delete Selected");

        addButton.setMaxWidth(Double.MAX_VALUE);
        updateButton.setMaxWidth(Double.MAX_VALUE);
        deleteButton.setMaxWidth(Double.MAX_VALUE);

        ListView<Event> eventList = new ListView<>();
        eventList.getItems().addAll(manager.getEvents());

        TextArea detailsArea = new TextArea();
        detailsArea.setEditable(false);
        detailsArea.setPromptText("Select an event to see details...");

        // Selection Logic: Update fields and show full details
        eventList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                titleField.setText(newVal.getTitle());
                dateField.setText(newVal.getDate());
                locationField.setText(newVal.getLocation());

                StringBuilder sb = new StringBuilder();
                sb.append("Event: ").append(newVal.getTitle()).append("\n");
                sb.append("Location: ").append(newVal.getLocation()).append("\n");
                sb.append("Participants:\n");
                for (Participant p : newVal.getParticipants()) {
                    sb.append("- ").append(p.getInfo()).append("\n");
                }
                detailsArea.setText(sb.toString());
            }
        });

        // ADD LOGIC with Participant integration
        addButton.setOnAction(e -> {
            Organizer org = new Organizer(1, organizerField.getText(), "staff@ewu.edu", "Admin");
            Event event = new Event(manager.getEvents().size() + 1, titleField.getText(),
                    dateField.getText(), locationField.getText(), org);

            // Link Participant to Event
            if (!pNameField.getText().isEmpty()) {
                Participant p = new Participant(101, pNameField.getText(), "student@ewu.edu", pIdField.getText());
                event.addParticipant(p);
            }

            manager.addEvent(event);
            eventList.getItems().add(event);
            clearFields(titleField, dateField, locationField, organizerField, pNameField, pIdField);
        });

        // DELETE and UPDATE LOGIC
        deleteButton.setOnAction(e -> {
            Event selected = eventList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                manager.deleteEvent(selected);
                eventList.getItems().remove(selected);
                detailsArea.clear();
            }
        });

        updateButton.setOnAction(e -> {
            Event selected = eventList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setTitle(titleField.getText());
                selected.setDate(dateField.getText());
                selected.setLocation(locationField.getText());
                manager.updateEvent();
                eventList.refresh();
            }
        });

        VBox formBox = new VBox(10, heading, new Separator(), new Label("Event Info"), titleField, dateField, locationField,
                organizerField, new Label("Add First Participant"), pNameField, pIdField,
                addButton, updateButton, deleteButton);
        formBox.setPadding(new Insets(15));
        formBox.setPrefWidth(250);
        formBox.setStyle("-fx-background-color: #f4f6f8;");

        VBox listBox = new VBox(8, new Label("Scheduled Events"), eventList, new Label("Details"), detailsArea);
        listBox.setPadding(new Insets(15));
        HBox.setHgrow(listBox, Priority.ALWAYS);

        HBox root = new HBox(10, formBox, listBox);
        Scene scene = new Scene(root, 850, 550);
        stage.setTitle("NEXUS");
        stage.setScene(scene);
        stage.show();
    }

    private void clearFields(TextField... fields) {
        for (TextField f : fields) f.clear();
    }

    public static void main(String[] args) { launch(args); }
}