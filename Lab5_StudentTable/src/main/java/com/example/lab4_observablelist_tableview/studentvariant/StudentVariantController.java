
package com.example.lab4_observablelist_tableview.studentvariant;

import com.example.lab4_observablelist_tableview.StudentVariantApplication;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class StudentVariantController {

    @FXML private Label groupNameLabel;
    @FXML private Label facultyLabel;
    @FXML private Label courseLabel;

    @FXML private TableView<Student> studentTable;

    @FXML private TableColumn<Student, String> lastNameColumn;
    @FXML private TableColumn<Student, String> firstNameColumn;
    @FXML private TableColumn<Student, String> middleNameColumn;
    @FXML private TableColumn<Student, String> specialtyColumn;

    @FXML private Label selectedLastNameLabel;
    @FXML private Label selectedFirstNameLabel;
    @FXML private Label selectedMiddleNameLabel;
    @FXML private Label selectedSpecialtyLabel;

    @FXML private Button addButton;
    @FXML private Button editButton;
    @FXML private Button removeButton;

    private StudentVariantApplication mainApp;

    private final StudentGroup studentGroup =
            new StudentGroup("ИСТ-331", "КТ и ИБ", "3");

    public void setMainApp(StudentVariantApplication mainApp) {
        this.mainApp = mainApp;
    }

    @FXML
    private void initialize() {

        groupNameLabel.setText(
                "Группа: " + studentGroup.getGroupName()
        );

        facultyLabel.setText(
                "Факультет: " + studentGroup.getFaculty()
        );

        courseLabel.setText(
                "Курс: " + studentGroup.getCourse()
        );

        lastNameColumn.setCellValueFactory(
                data -> data.getValue().lastNameProperty()
        );

        firstNameColumn.setCellValueFactory(
                data -> data.getValue().firstNameProperty()
        );

        middleNameColumn.setCellValueFactory(
                data -> data.getValue().middleNameProperty()
        );

        specialtyColumn.setCellValueFactory(
                data -> data.getValue().specialtyProperty()
        );

        studentTable.setItems(studentGroup.getStudents());

        studentTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        showStudentDetails(null);

        studentTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    showStudentDetails(newValue);
                    updateButtons();
                });

        updateButtons();
    }

    private void showStudentDetails(Student student) {

        if (student == null) {
            selectedLastNameLabel.setText("—");
            selectedFirstNameLabel.setText("—");
            selectedMiddleNameLabel.setText("—");
            selectedSpecialtyLabel.setText("—");
            return;
        }

        selectedLastNameLabel.setText(student.getLastName());
        selectedFirstNameLabel.setText(student.getFirstName());
        selectedMiddleNameLabel.setText(student.getMiddleName());
        selectedSpecialtyLabel.setText(student.getSpecialty());
    }

    private void updateButtons() {

        boolean noSelection =
                studentTable.getSelectionModel()
                        .getSelectedItem() == null;

        editButton.setDisable(noSelection);
        removeButton.setDisable(noSelection);
    }

    @FXML
    private void handleRemoveStudent() {

        Student selected =
                studentTable.getSelectionModel().getSelectedItem();

        if (selected != null) {
            studentGroup.getStudents().remove(selected);
        }
    }

    @FXML
    private void handleAddStudent() {

        Student newStudent = new Student("", "", "", "");

        boolean saveClicked =
                mainApp.showStudentDialog(newStudent);

        if (saveClicked) {
            studentGroup.getStudents().add(newStudent);
            studentTable.getSelectionModel().select(newStudent);
        }
    }

    @FXML
    private void handleEditStudent() {

        Student selected =
                studentTable.getSelectionModel().getSelectedItem();

        if (selected != null) {

            boolean saveClicked =
                    mainApp.showStudentDialog(selected);

            if (saveClicked) {
                showStudentDetails(selected);
                studentTable.refresh();
            }
        }
    }
}
