package dao;
import domain.*;
import java.sql.*;
import java.util.*;
public class StudentDao {
    public List<StudentGroup> groups() throws SQLException {
        List<StudentGroup> list = new ArrayList<>();
        try (Connection c = Database.open(); PreparedStatement p = c.prepareStatement("SELECT * FROM student_groups ORDER BY id"); ResultSet r = p.executeQuery()) {
            while(r.next()) list.add(new StudentGroup(r.getLong("id"),r.getString("group_name"),r.getString("faculty"),r.getInt("course"),r.getString("study_form")));
        } return list;
    }
    public List<Student> students() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.*, g.group_name,g.faculty,g.course,g.study_form FROM students s LEFT JOIN student_groups g ON s.group_id=g.id ORDER BY s.id";
        try (Connection c = Database.open(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while(r.next()) { Long gid = r.getObject("group_id") == null ? null : r.getLong("group_id"); java.sql.Date date = r.getDate("birth_date");
                StudentGroup g = gid == null ? null : new StudentGroup(gid,r.getString("group_name"),r.getString("faculty"),r.getInt("course"),r.getString("study_form"));
                list.add(new Student(r.getLong("id"),r.getString("last_name"),r.getString("first_name"),r.getString("middle_name"),date == null ? null : date.toLocalDate(),r.getString("phone"),r.getString("email"),gid,g));
            }
        } return list;
    }
    public void execute(String sql, Object... args) throws SQLException {
        try(Connection c=Database.open(); PreparedStatement p=c.prepareStatement(sql)) {
            for(int i=0;i<args.length;i++) p.setObject(i+1,args[i]);
            p.executeUpdate();
        }
    }
}
