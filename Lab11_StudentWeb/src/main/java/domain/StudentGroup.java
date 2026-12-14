package domain;

public class StudentGroup {
    private Long id;
    private String groupName;
    private String faculty;
    private Integer course;
    private String studyForm;

    public StudentGroup() {}

    public StudentGroup(String groupName, String faculty, Integer course, String studyForm) {
        this.groupName = groupName;
        this.faculty = faculty;
        this.course = course;
        this.studyForm = studyForm;
    }

    public StudentGroup(Long id, String groupName, String faculty, Integer course, String studyForm) {
        this.id = id;
        this.groupName = groupName;
        this.faculty = faculty;
        this.course = course;
        this.studyForm = studyForm;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public Integer getCourse() { return course; }
    public void setCourse(Integer course) { this.course = course; }

    public String getStudyForm() { return studyForm; }
    public void setStudyForm(String studyForm) { this.studyForm = studyForm; }

    @Override
    public String toString() {
        return "StudentGroup {" + "id = " + id + ", groupName = " + groupName + ", faculty = " + faculty + ", course = " + course + ", studyForm = " + studyForm + "}";
    }
}
