package com.example.lab7;
import javafx.fxml.*; import javafx.scene.*; import javafx.scene.control.*; import javafx.scene.image.Image; import javafx.stage.*; import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import java.util.prefs.Preferences;
import jakarta.xml.bind.*;
import javax.xml.stream.XMLInputFactory;
import java.nio.file.Files;
public class StudentVariantController {
 private final Preferences prefs = Preferences.userNodeForPackage(StudentVariantController.class);
 private File currentFile;
 private Stage window(){ return (Stage) studentTable.getScene().getWindow(); }
 private void setFile(File file){
  currentFile=file;
  if(file==null) prefs.remove("filePath"); else prefs.put("filePath",file.getAbsolutePath());
  window().setTitle("Лабораторная работа 7 — Студенческая группа и студент"+(file==null?"":" — "+file.getName()));
 }
 public void restoreLastFile(){
  String path=prefs.get("filePath",null);
  if(path!=null) loadFile(new File(path));
 }
 private void error(String message, Exception e){
  Alert alert=new Alert(Alert.AlertType.ERROR,message+"\n"+e.getMessage());
  alert.initOwner(window()); alert.getDialogPane().getStylesheets().add(getClass().getResource("DarkTheme.css").toExternalForm()); alert.showAndWait();
 }
 private void loadFile(File file){
  try(var in=Files.newInputStream(file.toPath())){
   XMLInputFactory factory=XMLInputFactory.newFactory();
   factory.setProperty(XMLInputFactory.SUPPORT_DTD,false);
   factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES,false);
   var reader=factory.createXMLStreamReader(in);
   StudentListWrapper wrapper;
   try { wrapper=(StudentListWrapper) JAXBContext.newInstance(StudentListWrapper.class).createUnmarshaller().unmarshal(reader); }
   finally { reader.close(); }
   group.getStudents().setAll(wrapper.getStudents());
   studentTable.getSelectionModel().clearSelection(); showDetails(null); setFile(file);
  } catch(Exception e){ error("Не удалось загрузить XML-файл",e); }
 }
 private void saveFile(File file){
  try {
   Marshaller m=JAXBContext.newInstance(StudentListWrapper.class).createMarshaller();
   m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT,true);
   StudentListWrapper wrapper=new StudentListWrapper(); wrapper.setStudents(new ArrayList<>(group.getStudents()));
   m.marshal(wrapper,file); setFile(file);
  } catch(Exception e){ error("Не удалось сохранить XML-файл",e); }
 }
 private FileChooser chooser(String title){
  FileChooser c=new FileChooser(); c.setTitle(title); c.getExtensionFilters().add(new FileChooser.ExtensionFilter("XML-файлы (*.xml)","*.xml"));
  if(currentFile!=null && currentFile.getAbsoluteFile().getParentFile().isDirectory()) c.setInitialDirectory(currentFile.getAbsoluteFile().getParentFile());
  return c;
 }
 @FXML private void handleNew(){ group.getStudents().clear(); showDetails(null); setFile(null); }
 @FXML private void handleOpen(){ File f=chooser("Открыть список студентов").showOpenDialog(window()); if(f!=null) loadFile(f); }
 @FXML private void handleSave(){ if(currentFile==null) handleSaveAs(); else saveFile(currentFile); }
 @FXML private void handleSaveAs(){ FileChooser c=chooser("Сохранить список студентов"); c.setInitialFileName("students.xml"); File f=c.showSaveDialog(window()); if(f!=null){ if(!f.getName().toLowerCase(java.util.Locale.ROOT).endsWith(".xml")) f=new File(f.getPath()+".xml"); saveFile(f); } }
 @FXML private void handleExit(){ window().close(); }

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
