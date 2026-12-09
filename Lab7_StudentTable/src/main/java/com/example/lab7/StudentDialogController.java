package com.example.lab7;
import javafx.fxml.FXML; import javafx.scene.control.*; import javafx.stage.Stage;
public class StudentDialogController {
 @FXML private TextField lastNameField,firstNameField,middleNameField,specialtyField;
 private Student student; private boolean saved;
 public void setStudent(Student s){student=s;
 lastNameField.setText(s.getLastName());
 firstNameField.setText(s.getFirstName());
 middleNameField.setText(s.getMiddleName());
 specialtyField.setText(s.getSpecialty());
 }
 public boolean isSaved(){return saved;}
 @FXML private void handleSave(){StringBuilder errors=new StringBuilder();
 if(lastNameField.getText().isBlank()) errors.append("Введите фамилию.\n");
 if(firstNameField.getText().isBlank()) errors.append("Введите имя.\n");
 if(middleNameField.getText().isBlank()) errors.append("Введите отчество.\n");
 if(specialtyField.getText().isBlank()) errors.append("Введите специальность.\n");
 if(errors.length()>0){Alert a=new Alert(Alert.AlertType.ERROR);a.initOwner(lastNameField.getScene().getWindow());a.setTitle("Ошибка ввода");a.setHeaderText("Проверьте введённые данные");a.setContentText(errors.toString());a.getDialogPane().getStylesheets().add(getClass().getResource("DarkTheme.css").toExternalForm());a.showAndWait();return;}
 student.setLastName(lastNameField.getText().trim());
 student.setFirstName(firstNameField.getText().trim());
 student.setMiddleName(middleNameField.getText().trim());
 student.setSpecialty(specialtyField.getText().trim());
 saved=true;close();}
 @FXML private void handleCancel(){close();} private void close(){((Stage)lastNameField.getScene().getWindow()).close();}
}
