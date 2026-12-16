package controller;
import dao.StudentDao;
import domain.Student;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/student")
public class StudentServlet extends HttpServlet {
    private final StudentDao dao = new StudentDao();
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setAttribute("groups", dao.groups());
            request.setAttribute("students", dao.students());
            String edit = request.getParameter("edit");
            if(edit != null) for(Student item : dao.students()) if(item.getId().equals(Long.valueOf(edit))) request.setAttribute("editing", item);
            request.getRequestDispatcher("/views/student.jsp").forward(request,response);
        } catch(SQLException e) { log("Database read failed", e); response.setStatus(500); response.setContentType("text/plain;charset=UTF-8"); response.getWriter().write("28P01".equals(e.getSQLState()) ? "Ошибка авторизации PostgreSQL. Проверьте пароль в database.properties и заново разверните приложение." : "Ошибка подключения или чтения PostgreSQL. Проверьте настройки базы данных. SQLState: " + e.getSQLState()); }
        catch(IllegalArgumentException e) { response.sendError(400); }
    }
    private String required(HttpServletRequest r,String key) {
        String value=r.getParameter(key); if(value==null || value.trim().isEmpty()) throw new IllegalArgumentException(key); return value.trim();
    }
    @Override protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action=request.getParameter("action");
            if("delete".equals(action)) {
                dao.execute("DELETE FROM students WHERE id=?",Long.valueOf(required(request,"id")));
            } else if("update".equals(action)) {
                dao.execute("UPDATE students SET last_name=?,first_name=?,middle_name=?,birth_date=?,group_id=?,phone=?,email=? WHERE id=?",required(request,"lastName"), required(request,"firstName"), required(request,"middleName"), java.sql.Date.valueOf(required(request,"birthDate")), Long.valueOf(required(request,"idGroup")), required(request,"phone"), required(request,"email"),Long.valueOf(required(request,"id")));
            } else if("add".equals(action)) {
                dao.addStudent(required(request,"lastName"), required(request,"firstName"), required(request,"middleName"), java.sql.Date.valueOf(required(request,"birthDate")), Long.valueOf(required(request,"idGroup")), required(request,"phone"), required(request,"email"));
            } else { response.sendError(400); return; }
            response.sendRedirect(request.getContextPath()+"/student" + ("add".equals(action) ? "?added=1" : ""));
        } catch(IllegalArgumentException e) { request.setAttribute("error","Проверьте заполнение полей."); doGet(request,response); }
        catch(SQLException e) { log("Database write failed",e); request.setAttribute("error","Не удалось сохранить изменения. Проверьте данные и связи между таблицами."); doGet(request,response); }
    }
}
