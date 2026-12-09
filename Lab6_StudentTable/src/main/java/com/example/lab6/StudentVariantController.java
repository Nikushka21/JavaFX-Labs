package com.example.lab6;
import javafx.fxml.*; import javafx.scene.*; import javafx.scene.control.*; import javafx.scene.image.Image; import javafx.stage.*; import java.io.IOException;
public class StudentVariantController {
 @FXML private Label groupNameLabel, facultyLabel, courseLabel;
 @FXML private TableView<Student> studentTable;
 @FXML private TableColumn<Student,String> lastNameColumn,firstNameColumn,middleNameColumn,specialtyColumn;
 @FXML private Label selectedLastNameLabel,selectedFirstNameLabel,selectedMiddleNameLabel,selectedSpecialtyLabel;
 @FXML private Button editButton,removeButton;
 private final StudentGroup group=new StudentGroup();
 @FXML private void initialize(){
 groupNameLabel.setText("Группа: "+group.getGroupName()); facultyLabel.setText("Факультет: "+group.getFaculty()); courseLabel.setText("Курс: "+group.getCourse());
 lastNameColumn.setCellValueFactory(d -> d.getValue().lastNameProperty());
 firstNameColumn.setCellValueFactory(d -> d.getValue().firstNameProperty());
 middleNameColumn.setCellValueFactory(d -> d.getValue().middleNameProperty());
 specialtyColumn.setCellValueFactory(d -> d.getValue().specialtyProperty());
 studentTable.setItems(group.getStudents()); studentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
 studentTable.getSelectionModel().selectedItemProperty().addListener((o,a,b)->showDetails(b)); showDetails(null);
 }
 private void showDetails(Student s){
 selectedLastNameLabel.setText(s==null?"—":s.getLastName());
 selectedFirstNameLabel.setText(s==null?"—":s.getFirstName());
 selectedMiddleNameLabel.setText(s==null?"—":s.getMiddleName());
 selectedSpecialtyLabel.setText(s==null?"—":s.getSpecialty());
 editButton.setDisable(s==null); removeButton.setDisable(s==null);
 }
 @FXML private void handleAddStudent(){ Student s=new Student("","","",""); if(showDialog(s)){group.getStudents().add(s);studentTable.getSelectionModel().select(s);} }
 @FXML private void handleEditStudent(){ Student s=studentTable.getSelectionModel().getSelectedItem(); if(s!=null && showDialog(s)) showDetails(s); }
 @FXML private void handleRemoveStudent(){ Student s=studentTable.getSelectionModel().getSelectedItem(); if(s!=null) group.getStudents().remove(s); }
 private boolean showDialog(Student s){
 try { FXMLLoader loader=new FXMLLoader(getClass().getResource("student-dialog.fxml")); Parent root=loader.load(); Stage stage=new Stage(); stage.initOwner(studentTable.getScene().getWindow()); stage.initModality(Modality.WINDOW_MODAL); stage.setTitle("Добавление / редактирование студента"); stage.getIcons().add(new Image(getClass().getResourceAsStream("images/student.png"))); stage.setScene(new Scene(root)); stage.setResizable(false); StudentDialogController controller=loader.getController(); controller.setStudent(s); stage.showAndWait(); return controller.isSaved(); }
 catch(IOException e){ Alert a=new Alert(Alert.AlertType.ERROR,"Не удалось открыть окно: "+e.getMessage()); a.showAndWait(); return false; }
 }
}
