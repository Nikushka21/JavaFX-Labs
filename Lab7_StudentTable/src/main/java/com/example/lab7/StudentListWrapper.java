package com.example.lab7;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;
@XmlRootElement(name="students")
public class StudentListWrapper {
 private List<Student> students = new ArrayList<>();
 @XmlElement(name="student")
 public List<Student> getStudents(){ return students; }
 public void setStudents(List<Student> students){ this.students=students; }
}
