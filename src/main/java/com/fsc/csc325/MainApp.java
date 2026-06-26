package com.fsc.csc325;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class MainApp extends Application {

    private TableView<Student> tableView;
    private TextField firstNameField;
    private TextField lastNameField;
    private TextField departmentField;
    private TextField majorField;
    private TextField emailField;
    private TextField imageURLField;
    private ImageView profileImageView;
    private StackPane imagePlaceholder;

    private final ObservableList<Student> studentList = FXCollections.observableArrayList();
    private int nextId = 1;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("FSC CSC325 _ Full Stack Project");

        BorderPane root = new BorderPane();

        root.setTop(buildMenuBar());
        root.setLeft(buildLeftPanel());
        root.setCenter(buildTableView());
        root.setRight(buildRightPanel());

        Scene scene = new Scene(root, 980, 620);
        scene.getStylesheets().add(
            getClass().getResource("/com/fsc/csc325/style.css").toExternalForm()
        );

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ── Menu Bar ─────────────────────────────────────────────────────────────

    private MenuBar buildMenuBar() {
        MenuBar menuBar = new MenuBar();
        menuBar.getStyleClass().add("app-menu-bar");

        // File
        Menu file = new Menu("File");
        MenuItem newItem  = new MenuItem("New");
        MenuItem openItem = new MenuItem("Open");
        MenuItem saveItem = new MenuItem("Save");
        MenuItem exit     = new MenuItem("Exit");
        exit.setOnAction(e -> Platform.exit());
        file.getItems().addAll(newItem, openItem, saveItem, new SeparatorMenuItem(), exit);

        // Edit
        Menu edit = new Menu("Edit");
        edit.getItems().addAll(new MenuItem("Cut"), new MenuItem("Copy"), new MenuItem("Paste"));

        // Theme
        Menu theme = new Menu("Theme");
        theme.getItems().addAll(new MenuItem("Default"), new MenuItem("Dark"));

        // Help
        Menu help = new Menu("Help");
        MenuItem about = new MenuItem("About");
        about.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION,
                "FSC CSC325 Full Stack Project\nJavaFX TableView Demo");
            a.setHeaderText("About");
            a.showAndWait();
        });
        help.getItems().add(about);

        menuBar.getMenus().addAll(file, edit, theme, help);
        return menuBar;
    }

    // ── Left Panel ────────────────────────────────────────────────────────────

    private VBox buildLeftPanel() {
        VBox panel = new VBox();
        panel.getStyleClass().add("left-panel");
        panel.setPrefWidth(145);
        panel.setPadding(new Insets(18, 10, 10, 10));
        panel.setAlignment(Pos.TOP_CENTER);

        profileImageView = new ImageView();
        profileImageView.setFitWidth(95);
        profileImageView.setFitHeight(95);
        profileImageView.setPreserveRatio(true);

        // Circular clip
        Circle clip = new Circle(47.5, 47.5, 47.5);
        profileImageView.setClip(clip);

        imagePlaceholder = new StackPane();
        imagePlaceholder.getStyleClass().add("profile-placeholder");
        imagePlaceholder.setPrefSize(100, 100);

        Label icon = new Label("👤");
        icon.setStyle("-fx-font-size: 52px;");

        imagePlaceholder.getChildren().addAll(icon, profileImageView);
        panel.getChildren().add(imagePlaceholder);
        return panel;
    }

    // ── TableView ─────────────────────────────────────────────────────────────

    private TableView<Student> buildTableView() {
        tableView = new TableView<>(studentList);
        tableView.getStyleClass().add("data-table");
        tableView.setPlaceholder(new Label("No content in table"));
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        tableView.getColumns().add(makeCol("ID",         "id",         60));
        tableView.getColumns().add(makeCol("First Name", "firstName",  120));
        tableView.getColumns().add(makeCol("Last Name",  "lastName",   120));
        tableView.getColumns().add(makeCol("Department", "department", 130));
        tableView.getColumns().add(makeCol("Major",      "major",      100));
        tableView.getColumns().add(makeCol("Email",      "email",      150));

        // Clicking a row populates the right-panel fields
        tableView.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, selected) -> {
                if (selected != null) populateFields(selected);
            }
        );

        return tableView;
    }

    private <T> TableColumn<Student, T> makeCol(String title, String property, double width) {
        TableColumn<Student, T> col = new TableColumn<>(title);
        col.setCellValueFactory(new PropertyValueFactory<>(property));
        col.setPrefWidth(width);
        return col;
    }

    // ── Right Panel ───────────────────────────────────────────────────────────

    private VBox buildRightPanel() {
        VBox panel = new VBox(9);
        panel.getStyleClass().add("right-panel");
        panel.setPrefWidth(215);
        panel.setPadding(new Insets(14));

        firstNameField  = field("First Name");
        lastNameField   = field("Last Name");
        departmentField = field("Department");
        majorField      = field("Major");
        emailField      = field("Email");
        imageURLField   = field("imageURL");

        Button clearBtn  = btn("Clear");
        Button addBtn    = btn("Add");
        Button deleteBtn = btn("Delete");
        Button editBtn   = btn("Edit");

        clearBtn .setOnAction(e -> clearFields());
        addBtn   .setOnAction(e -> addStudent());
        deleteBtn.setOnAction(e -> deleteStudent());
        editBtn  .setOnAction(e -> editStudent());

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        panel.getChildren().addAll(
            firstNameField, lastNameField, departmentField,
            majorField, emailField, imageURLField,
            spacer, clearBtn, addBtn, deleteBtn, editBtn
        );
        return panel;
    }

    private TextField field(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.getStyleClass().add("input-field");
        tf.setMaxWidth(Double.MAX_VALUE);
        return tf;
    }

    private Button btn(String label) {
        Button b = new Button(label);
        b.getStyleClass().add("action-button");
        b.setMaxWidth(Double.MAX_VALUE);
        return b;
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    private void addStudent() {
        String fn = firstNameField.getText().trim();
        String ln = lastNameField.getText().trim();
        if (fn.isEmpty() || ln.isEmpty()) {
            alert("First Name and Last Name are required.");
            return;
        }
        Student s = new Student(nextId++, fn, ln,
            departmentField.getText().trim(),
            majorField.getText().trim(),
            emailField.getText().trim(),
            imageURLField.getText().trim());
        studentList.add(s);
        loadProfileImage(s.getImageURL());
        clearFields();
    }

    private void deleteStudent() {
        Student sel = tableView.getSelectionModel().getSelectedItem();
        if (sel == null) { alert("Select a row to delete."); return; }
        studentList.remove(sel);
        clearFields();
    }

    private void editStudent() {
        Student sel = tableView.getSelectionModel().getSelectedItem();
        if (sel == null) { alert("Select a row to edit."); return; }
        sel.setFirstName (firstNameField .getText().trim());
        sel.setLastName  (lastNameField  .getText().trim());
        sel.setDepartment(departmentField.getText().trim());
        sel.setMajor     (majorField     .getText().trim());
        sel.setEmail     (emailField     .getText().trim());
        sel.setImageURL  (imageURLField  .getText().trim());
        tableView.refresh();
        loadProfileImage(sel.getImageURL());
    }

    private void clearFields() {
        firstNameField.clear();
        lastNameField.clear();
        departmentField.clear();
        majorField.clear();
        emailField.clear();
        imageURLField.clear();
        tableView.getSelectionModel().clearSelection();
        profileImageView.setImage(null);
    }

    private void populateFields(Student s) {
        firstNameField .setText(s.getFirstName());
        lastNameField  .setText(s.getLastName());
        departmentField.setText(s.getDepartment());
        majorField     .setText(s.getMajor());
        emailField     .setText(s.getEmail());
        imageURLField  .setText(s.getImageURL());
        loadProfileImage(s.getImageURL());
    }

    private void loadProfileImage(String url) {
        if (url == null || url.isBlank()) {
            profileImageView.setImage(null);
            return;
        }
        try {
            profileImageView.setImage(new Image(url, true));
        } catch (Exception ignored) {
            profileImageView.setImage(null);
        }
    }

    private void alert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
