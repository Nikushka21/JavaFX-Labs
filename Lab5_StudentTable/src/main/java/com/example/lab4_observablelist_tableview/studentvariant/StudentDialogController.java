package com.example.lab4_observablelist_tableview.studentvariant;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class StudentDialogController {

    @FXML private TextField lastNameField;
    @FXML private TextField firstNameField;
    @FXML private TextField middleNameField;
    @FXML private TextField specialtyField;

    private Stage dialogStage;
    private Student student;
    private boolean saveClicked = false;

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setStudent(Student student) {
        this.student = student;

        lastNameField.setText(student.getLastName());
        firstNameField.setText(student.getFirstName());
        middleNameField.setText(student.getMiddleName());
        specialtyField.setText(student.getSpecialty());
    }

    public boolean isSaveClicked() {
        return saveClicked;
    }

    @FXML
    private void handleSave() {
        if (isInputValid()) {
            student.lastNameProperty().set(
                    lastNameField.getText().trim()
            );
            student.firstNameProperty().set(
                    firstNameField.getText().trim()
            );
            student.middleNameProperty().set(
                    middleNameField.getText().trim()
            );
            student.specialtyProperty().set(
                    specialtyField.getText().trim()
            );

            saveClicked = true;
            dialogStage.close();
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    private boolean isInputValid() {
        StringBuilder errors = new StringBuilder();

        if (lastNameField.getText() == null ||
                lastNameField.getText().trim().isEmpty()) {
            errors.append("Введите фамилию.\n");
        }

        if (firstNameField.getText() == null ||
                firstNameField.getText().trim().isEmpty()) {
            errors.append("Введите имя.\n");
        }

        if (middleNameField.getText() == null ||
                middleNameField.getText().trim().isEmpty()) {
            errors.append("Введите отчество.\n");
        }

        if (specialtyField.getText() == null ||
                specialtyField.getText().trim().isEmpty()) {
            errors.append("Введите специальность.\n");
        }

        if (errors.length() == 0) {
            return true;
        }

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка ввода");
        alert.setHeaderText("Проверьте введённые данные");
        alert.setContentText(errors.toString());
        alert.showAndWait();

        return false;
    }
}
