package com.example.lab7;
import javafx.collections.*;
public class StudentGroup {
 private final String groupName="ИСТ-331", faculty="КТ и ИБ", course="3";
 private final ObservableList<Student> students=FXCollections.observableArrayList(
 new Student("Иванова","Анна","Сергеевна","Информационные технологии"),
 new Student("Петров","Иван","Алексеевич","Информационные технологии"),
 new Student("Смирнова","Мария","Дмитриевна","Информационные технологии"),
 new Student("Соколов","Алексей","Игоревич","Информационные технологии"));
 public String getGroupName(){return groupName;} public String getFaculty(){return faculty;} public String getCourse(){return course;}
 public ObservableList<Student> getStudents(){return students;}
}
