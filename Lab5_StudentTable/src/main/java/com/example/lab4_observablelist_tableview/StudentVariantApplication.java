package com.example.lab4_observablelist_tableview;

import com.example.lab4_observablelist_tableview.studentvariant.Student;
import com.example.lab4_observablelist_tableview.studentvariant.StudentDialogController;
import com.example.lab4_observablelist_tableview.studentvariant.StudentVariantController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentVariantApplication extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        this.primaryStage = stage;

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/example/lab4_observablelist_tableview/studentvariant/student-variant.fxml"
                )
        );

        Parent root = loader.load();

        StudentVariantController controller = loader.getController();
        controller.setMainApp(this);

        Scene scene = new Scene(root);

        stage.setTitle("Лабораторная работа 5 — Студенческая группа и студент");
        stage.setScene(scene);
        stage.show();
    }

    public boolean showStudentDialog(Student student) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/lab4_observablelist_tableview/studentvariant/student-dialog.fxml"
                    )
            );

            Parent root = loader.load();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Добавление / редактирование студента");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(primaryStage);

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);
            dialogStage.setResizable(false);

            StudentDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setStudent(student);

            dialogStage.showAndWait();

            return controller.isSaveClicked();

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
