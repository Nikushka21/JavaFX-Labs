package com.example.lab6;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
public class StudentVariantApplication extends Application {
 public void start(Stage stage) throws Exception {
  Scene scene = new Scene(FXMLLoader.load(getClass().getResource("student-variant.fxml")));
  stage.getIcons().add(new Image(getClass().getResourceAsStream("images/student.png")));
  stage.setTitle("Лабораторная работа 6 — Студенческая группа и студент");
  stage.setScene(scene); stage.setMinWidth(850); stage.setMinHeight(580); stage.show();
 }
 public static void main(String[] args) { launch(args); }
}
