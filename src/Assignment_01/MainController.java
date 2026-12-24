package Assignment_01;

import javafx.fxml.FXML;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

public class MainController {

    private StudentGradesManagementSystem system
            = new StudentGradesManagementSystem(100);

    @FXML
    private TextField idField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField gradeField;

    @FXML
    private TableView<ObservableList<String>> studentsTable;

    @FXML
    private TableColumn<ObservableList<String>, String> idColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> nameColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> gradeColumn;

    @FXML
    private Label statusLabel;

    // Statistical Analysis Labels
    @FXML
    private Label totalLabel;

    @FXML
    private Label averageLabel;

    @FXML
    private Label highestLabel;

    @FXML
    private Label lowestLabel;

// Grade Categories Labels
    @FXML
    private Label failLabel;

    @FXML
    private Label passLabel;

    @FXML
    private Label goodLabel;

    @FXML
    private Label veryGoodLabel;

    @FXML
    private Label excellentLabel;

    // Grade Check Components
    @FXML
    private TextField gradeCheckField;

    @FXML
    private Label gradeCheckResultLabel;

    // Grade Distribution Chart
    @FXML
    private BarChart<String, Number> gradeChart;

    @FXML
    private void initialize() {

        idColumn.setCellValueFactory(data
                -> new SimpleStringProperty(data.getValue().get(0)));

        nameColumn.setCellValueFactory(data
                -> new SimpleStringProperty(data.getValue().get(1)));

        gradeColumn.setCellValueFactory(data
                -> new SimpleStringProperty(data.getValue().get(2)));

        refreshTable();
        refreshStatistics();
        refreshChart();

    }

    // Add Student
    @FXML
    private void handleAddStudent() {

        try {

            String idText = idField.getText().trim();
            String name = nameField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (idText.isEmpty() || name.isEmpty()
                    || gradeText.isEmpty()) {

                showError("All fields are required!");
                return;
            }

            int id = Integer.parseInt(idText);
            double grade = Double.parseDouble(gradeText);

            if (id <= 0) {
                showError("Student ID must be positive!");
                return;
            }

            if (!Double.isFinite(grade)
                    || grade < 0 || grade > 100) {

                showError("Grade must be between 0 and 100!");
                return;
            }

            if (system.searchStudent(id) != -1) {

                showError("Student ID already exists!");
                return;
            }

            boolean added = system.addStudent(id, name, grade);

            if (added) {

                refreshTable();
                refreshStatistics();
                refreshChart();

                gradeCheckResultLabel.setText("Enter a grade to check.");

                idField.clear();
                nameField.clear();
                gradeField.clear();

                statusLabel.setText(
                        "Student Added Successfully!");

            } else {

                showError("Cannot add student. System may be full.");
            }

        } catch (NumberFormatException e) {

            showError("Student ID and Grade must be valid numbers!");
        }
    }

    // Refresh Table
    private void refreshTable() {

        ObservableList<ObservableList<String>> data
                = FXCollections.observableArrayList();

        for (int i = 0; i < system.totalStudents(); i++) {

            ObservableList<String> row
                    = FXCollections.observableArrayList(
                            String.valueOf(system.getStudentId(i)),
                            system.getStudentName(i),
                            String.valueOf(system.getStudentGrade(i))
                    );

            data.add(row);
        }

        studentsTable.setItems(data);
    }

    // Display Error Message
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();

        statusLabel.setText(message);
    }

    // Search Student
    @FXML
    private void handleSearchStudent() {

        try {

            String idText = idField.getText().trim();

            if (idText.isEmpty()) {
                showError("Please enter Student ID!");
                return;
            }

            int id = Integer.parseInt(idText);

            if (id <= 0) {
                showError("Student ID must be positive!");
                return;
            }

            int index = system.searchStudent(id);

            if (index == -1) {

                studentsTable.getSelectionModel().clearSelection();

                showError("Student Not Found!");
                return;
            }

            // Select Student In Table
            studentsTable.getSelectionModel().select(index);

            // Scroll To Student
            studentsTable.scrollTo(index);

            // Display Student Information
            nameField.setText(system.getStudentName(index));

            gradeField.setText(
                    String.valueOf(system.getStudentGrade(index))
            );

            statusLabel.setText("Student Found Successfully!");

        } catch (NumberFormatException e) {

            showError("Student ID must be a valid number!");
        }
    }

// Remove Student
    @FXML
    private void handleRemoveStudent() {

        try {

            String idText = idField.getText().trim();

            if (idText.isEmpty()) {
                showError("Please enter Student ID!");
                return;
            }

            int id = Integer.parseInt(idText);

            if (id <= 0) {
                showError("Student ID must be positive!");
                return;
            }

            // Search For Student
            int index = system.searchStudent(id);

            if (index == -1) {
                showError("Student Not Found!");
                return;
            }

            // Remove Student
            boolean removed = system.removeStudent(id);

            if (removed) {

                // Refresh Table
                refreshTable();
                refreshStatistics();
                refreshChart();

                gradeCheckResultLabel.setText("Enter a grade to check.");

                // Clear Input Fields
                idField.clear();
                nameField.clear();
                gradeField.clear();

                // Clear Table Selection
                studentsTable.getSelectionModel().clearSelection();

                statusLabel.setText(
                        "Student Removed Successfully!");

            } else {

                showError("Failed To Remove Student!");
            }

        } catch (NumberFormatException e) {

            showError("Student ID must be a valid number!");
        }
    }

    // Clear Input Fields
    // Clear Input Fields
    @FXML
    private void handleClearFields() {

        idField.clear();
        nameField.clear();
        gradeField.clear();

        gradeCheckField.clear();

        gradeCheckResultLabel.setText("Enter a grade to check.");

        studentsTable.getSelectionModel().clearSelection();

        statusLabel.setText("Input Fields Cleared!");
    }

    // Refresh Statistical Information
    private void refreshStatistics() {

        int total = system.totalStudents();

        // Total Students
        totalLabel.setText("Total Students: " + total);

        // Average, Highest, Lowest
        if (total == 0) {

            averageLabel.setText("Average Grade: N/A");
            highestLabel.setText("Highest Grade: N/A");
            lowestLabel.setText("Lowest Grade: N/A");

        } else {

            averageLabel.setText(
                    String.format("Average Grade: %.2f",
                            system.averageGrade()));

            highestLabel.setText(
                    "Highest Grade: " + system.highestGrade());

            lowestLabel.setText(
                    "Lowest Grade: " + system.lowestGrade());
        }

        // Grade Categories
        int[][] categories = system.calculateGradeCategories();

        failLabel.setText("Fail: " + categories[0][1]);

        passLabel.setText("Pass: " + categories[1][1]);

        goodLabel.setText("Good: " + categories[2][1]);

        veryGoodLabel.setText(
                "Very Good: " + categories[3][1]);

        excellentLabel.setText(
                "Excellent: " + categories[4][1]);
    }

    // Check Grade Frequency And Existence
    @FXML
    private void handleCheckGrade() {

        try {

            String gradeText = gradeCheckField.getText().trim();

            // Check Empty Input
            if (gradeText.isEmpty()) {
                showError("Please enter a grade!");
                return;
            }

            double grade = Double.parseDouble(gradeText);

            // Validate Grade
            if (!Double.isFinite(grade)
                    || grade < 0 || grade > 100) {

                showError("Grade must be between 0 and 100!");
                return;
            }

            // Check Grade Existence
            boolean exists = system.gradeExists(grade);

            // Check Grade Frequency
            int frequency = system.gradeFrequency(grade);

            // Display Result
            gradeCheckResultLabel.setText(
                    "Exists: " + (exists ? "Yes" : "No")
                    + " | Frequency: " + frequency
            );

            statusLabel.setText("Grade Checked Successfully!");

        } catch (NumberFormatException e) {

            showError("Please enter a valid numeric grade!");
        }
    }

    // Refresh Grade Distribution Chart
    private void refreshChart() {

        // Get Grade Categories
        int[][] categories = system.calculateGradeCategories();

        // Get Category Names
        String[] categoryNames = system.getCategoryNames();

        // Create Chart Series
        XYChart.Series<String, Number> series
                = new XYChart.Series<>();

        series.setName("Students");

        // Add Categories To Chart
        for (int i = 0; i < categories.length; i++) {

            series.getData().add(
                    new XYChart.Data<>(
                            categoryNames[i],
                            categories[i][1]
                    )
            );
        }

        // Update Chart
        gradeChart.getData().setAll(series);

        gradeChart.setAnimated(false);
        gradeChart.setLegendVisible(false);
    }

}
