package domain;

import java.time.LocalDate;

public class Student {
    private Long id;
    private String lastName;
    private String firstName;
    private String middleName;
    private LocalDate birthDate;
    private String phone;
    private String email;
    private Long idGroup;
    private StudentGroup studentGroup;

    public Student() {}

    public Student(String lastName, String firstName, String middleName, LocalDate birthDate, String phone, String email, StudentGroup studentGroup) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
        this.studentGroup = studentGroup;
    }

    public Student(String lastName, String firstName, String middleName, LocalDate birthDate, String phone, String email, Long idGroup, StudentGroup studentGroup) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
        this.idGroup = idGroup;
        this.studentGroup = studentGroup;
    }

    public Student(Long id, String lastName, String firstName, String middleName, LocalDate birthDate, String phone, String email, Long idGroup, StudentGroup studentGroup) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
        this.idGroup = idGroup;
        this.studentGroup = studentGroup;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getIdGroup() { return idGroup; }
    public void setIdGroup(Long idGroup) { this.idGroup = idGroup; }

    public StudentGroup getStudentGroup() { return studentGroup; }
    public void setStudentGroup(StudentGroup studentGroup) { this.studentGroup = studentGroup; }

    public String getGroupName() {
        return studentGroup == null ? null : studentGroup.getGroupName();
    }

    @Override
    public String toString() {
        return "Student {" + "id = " + id + ", lastName = " + lastName + ", firstName = " + firstName + ", middleName = " + middleName + ", birthDate = " + birthDate + ", phone = " + phone + ", email = " + email + ", idGroup = " + idGroup + ", studentGroup = " + studentGroup + "}";
    }
}
