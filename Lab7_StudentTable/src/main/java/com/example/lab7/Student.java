package com.example.lab7;
import javafx.beans.property.*;
public class Student {
 private final StringProperty lastName = new SimpleStringProperty();
 public String getLastName() { return lastName.get(); }
 public void setLastName(String value) { lastName.set(value); }
 public StringProperty lastNameProperty() { return lastName; }
 private final StringProperty firstName = new SimpleStringProperty();
 public String getFirstName() { return firstName.get(); }
 public void setFirstName(String value) { firstName.set(value); }
 public StringProperty firstNameProperty() { return firstName; }
 private final StringProperty middleName = new SimpleStringProperty();
 public String getMiddleName() { return middleName.get(); }
 public void setMiddleName(String value) { middleName.set(value); }
 public StringProperty middleNameProperty() { return middleName; }
 private final StringProperty specialty = new SimpleStringProperty();
 public String getSpecialty() { return specialty.get(); }
 public void setSpecialty(String value) { specialty.set(value); }
 public StringProperty specialtyProperty() { return specialty; }
 public Student() { this("", "", "", ""); }
 public Student(String a,String b,String c,String d) { setLastName(a);setFirstName(b);setMiddleName(c);setSpecialty(d); }
}
