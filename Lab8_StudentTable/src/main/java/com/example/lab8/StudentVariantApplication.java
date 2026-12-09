package com.example.lab8;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
public class StudentVariantApplication extends Application {
 public void start(Stage stage) throws Exception {
  FXMLLoader loader = new FXMLLoader(getClass().getResource("student-variant.fxml"));
  Scene scene = new Scene(loader.load());
  StudentVariantController controller = loader.getController();
  stage.getIcons().add(new Image(getClass().getResourceAsStream("images/student.png")));
  stage.setTitle("Лабораторная работа 8 — Студенческая группа и студент");
  stage.setScene(scene); stage.setMinWidth(850); stage.setMinHeight(580); stage.show(); controller.restoreLastFile();
 }
 public static void main(String[] args) { launch(args); }
}
